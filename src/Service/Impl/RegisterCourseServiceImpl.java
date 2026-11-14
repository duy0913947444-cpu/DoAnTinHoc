package Service.Impl;

import Repository.IRegisterCourseRepository;
import Service.IRegisterCourseService;

public class RegisterCourseServiceImpl implements IRegisterCourseService {
    private final IRegisterCourseRepository registerCourseRepository;

    public RegisterCourseServiceImpl(IRegisterCourseRepository registerCourseRepository) {
        this.registerCourseRepository = registerCourseRepository;
    }
}
