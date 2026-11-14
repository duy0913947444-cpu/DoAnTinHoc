package Controller;

import Service.IRegisterCourseService;

public class RegisterCourseController {
    private final IRegisterCourseService registerCourseService;

    public RegisterCourseController(IRegisterCourseService registerCourseService) {
        this.registerCourseService = registerCourseService;
    }
}
