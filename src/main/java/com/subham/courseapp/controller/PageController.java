package com.subham.courseapp.controller;

import com.subham.courseapp.entity.Role;
import com.subham.courseapp.repo.*;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import com.subham.courseapp.entity.Course;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class PageController {
    private final ICourseRepo courses;
    private final EnrollmentRepository enrollments;
    private final PaymentRepository payments;
    private final ReviewRepository reviews;
    private final UserRepository users;

    public PageController(ICourseRepo c, EnrollmentRepository e, PaymentRepository p, ReviewRepository r, UserRepository u) {
        courses = c;
        enrollments = e;
        payments = p;
        reviews = r;
        users = u;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/dashboard")
    public String dashboard(Authentication a) {
        var u = users.findByEmail(a.getName()).orElseThrow();
        return switch (u.getRole()) {
            case ADMIN -> "redirect:/admin/dashboard";
            case TRAINER -> "redirect:/trainer/dashboard";
            case STUDENT -> "redirect:/student/dashboard";
        };
    }

    @GetMapping("/student/dashboard")
    public String student(Authentication a, Model m) {
        var u = users.findByEmail(a.getName()).orElseThrow();
        m.addAttribute("name", u.getFullName());
        m.addAttribute("courses", courses.count());
        m.addAttribute("enrollments", enrollments.findByUser(u).size());
        m.addAttribute("payments", payments.findByEnrollment_User(u).size());
        return "student-dashboard";
    }

    @GetMapping("/student/courses")
    public String studentCourses(Model m) {
        m.addAttribute("courses", courses.findAll());
        return "student-courses";
    }

    @GetMapping("/student/my-courses")
    public String myCourses(Authentication a, Model m) {
        var user = users.findByEmail(a.getName()).orElseThrow();

        var studentEnrollments = enrollments.findByUser(user);
        m.addAttribute("enrollments", studentEnrollments);

        var paidEnrollmentIds = payments.findByEnrollment_User(user)
                .stream()
                .map(p -> p.getEnrollment().getId().toString())
                .collect(java.util.stream.Collectors.toSet());

        m.addAttribute("paidEnrollmentIds", paidEnrollmentIds);

        return "my-courses";
    }

    @GetMapping("/student/payments")
    public String studentPayments(Authentication a, Model m) {
        m.addAttribute("payments", payments.findByEnrollment_User(users.findByEmail(a.getName()).orElseThrow()));
        return "payment-history";
    }

    @GetMapping("/student/reviews")
    public String studentReviews(Authentication a, Model m) {
        m.addAttribute("reviews", reviews.findByUser(users.findByEmail(a.getName()).orElseThrow()));
        return "my-reviews";
    }

    @GetMapping("/trainer/dashboard")
    public String trainer(Authentication a, Model m) {
        m.addAttribute("name", users.findByEmail(a.getName()).orElseThrow().getFullName());
        return "trainer-dashboard";
    }

    @GetMapping("/trainer/my-courses")
    public String trainerCourses(Authentication a, Model m) {
        m.addAttribute("courses", courses.findByTrainerName(a.getName()));
        return "trainer-courses";
    }

    @GetMapping("/trainer/students")
    public String trainerStudents(Authentication a, Model m) {
        m.addAttribute("enrollments", enrollments.findByCourse_TrainerName(a.getName()));
        return "trainer-students";
    }

    @GetMapping("/admin/dashboard")
    public String admin(Model m) {
        m.addAttribute("users", users.count());
        m.addAttribute("courses", courses.count());
        m.addAttribute("enrollments", enrollments.count());
        m.addAttribute("payments", payments.count());
        return "admin-dashboard";
    }

    @GetMapping("/admin/users")
    public String adminUsers(Model m) {
        m.addAttribute("users", users.findAll());
        return "admin-users";
    }

    @GetMapping("/admin/courses")
    public String adminCourses(Model m) {

        m.addAttribute("courses", courses.findAll());

        // Fetch only registered trainers
        m.addAttribute("trainers", users.findByRole(Role.TRAINER));

        return "admin-courses";
    }

    @GetMapping("/admin/enrollments")
    public String adminEnrollments(Model model) {

        model.addAttribute("enrollments", enrollments.findAll());

        return "admin-enrollments";
    }

    @GetMapping("/admin/courses/new")
    public String newCourse(Model model) {
        model.addAttribute("course", new Course());
        return "admin-course-form";
    }

    @PostMapping("/admin/courses/create")
    public String createCourse(
            @ModelAttribute Course course,
            RedirectAttributes redirectAttributes) {

        course.setId(null);
        courses.save(course);

        redirectAttributes.addFlashAttribute(
                "successMessage", "Course created successfully!");

        return "redirect:/admin/courses";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @GetMapping("/verify-otp")
    public String verifyOtpPage() {
        return "verify-otp";
    }

    @PostMapping("/admin/users/update-role")
    public String updateUserRole(
            @RequestParam Long userId,
            @RequestParam Role role,
            Authentication authentication,
            RedirectAttributes redirectAttributes) {

        var user = users.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Prevent admin from changing their own role
        if (user.getEmail().equals(authentication.getName())) {
            redirectAttributes.addFlashAttribute(
                    "errorMessage", "You cannot change your own role!");
            return "redirect:/admin/users";
        }

        user.setRole(role);
        users.save(user);

        redirectAttributes.addFlashAttribute(
                "successMessage", "User role updated successfully!");

        return "redirect:/admin/users";
    }
    @PostMapping("/admin/courses/assign-trainer")
    public String assignTrainer(
            @RequestParam Integer courseId,
            @RequestParam String trainerEmail,
            RedirectAttributes redirectAttributes) {

        // Find course
        Course course = courses.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        // Find trainer
        var trainer = users.findByEmail(trainerEmail)
                .orElseThrow(() -> new RuntimeException("Trainer not found"));

        // Verify user has TRAINER role
        if (trainer.getRole() != Role.TRAINER) {
            throw new IllegalArgumentException("Selected user is not a trainer");
        }

        // Assign trainer email to course
        course.setTrainerName(trainer.getEmail());

        courses.save(course);

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Trainer assigned successfully!");

        return "redirect:/admin/courses";
    }
}
