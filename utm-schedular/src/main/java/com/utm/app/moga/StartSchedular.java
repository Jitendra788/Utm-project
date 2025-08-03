package com.utm.app.moga;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.utm.app.constants.Constants;
import com.utm.app.dto.ApiResponseDto;
import com.utm.app.dto.ApiResponseDto.ApiResponseDtoBuilder;
import com.utm.app.repository.ClassroomRepository;
import com.utm.app.repository.CourseRepository;
import com.utm.app.repository.SectionRepository;
import com.utm.app.repository.UserRepository;

@CrossOrigin(origins = "*", maxAge = 36000000)
@RestController
@RequestMapping(Constants.API_BASE_URL)
public class StartSchedular {

	@Autowired
	private UserRepository userRepository;
	@Autowired
	private CourseRepository courseRepository;
	@Autowired
	private SectionRepository sectionRepository;
	@Autowired
	private ClassroomRepository classroomRepository;

	@RequestMapping(value = "/schedular/start", produces = MediaType.APPLICATION_JSON_VALUE, method = RequestMethod.GET)
	public ApiResponseDto startSchedular() {
		ApiResponseDtoBuilder apiResponseDtoBuilder = new ApiResponseDtoBuilder();
		try {
//			List<User> users = userRepository.findAll();
//			List<MogaLecturer> lecturers = new ArrayList<>();
//			List<MogaStudent> students = new ArrayList<>();
//			for (User user : users) {
//				if (user.getRole() == 1) {
//					MogaLecturer mogaLecturer = new MogaLecturer(user.getId(), null);
//					lecturers.add(mogaLecturer);
//				} else if (user.getRole() == 2) {
//					MogaStudent mogaStudent = new MogaStudent(user.getId(), user.getFullName(), null);
//					students.add(mogaStudent);
//				}
//			}
//			List<Course> courses = courseRepository.findAll();
//			List<Section> sections = sectionRepository.findAll();
//			List<MogaCourse> mogaCourses = new ArrayList<>();
//			for (Section section : sections) {
//				if (section.getCourseId() != null) {
//					Optional<Course> course = courseRepository.findById(section.getCourseId());
//					if (course.isPresent()) {
//						MogaCourse mogaCourse = new MogaCourse(course.get().getId(), course.get().getName(),
//								section.getId(), section.getName(), section.getCapacity());
//						mogaCourses.add(mogaCourse);
//					}
//				}
//			}
//
//			List<Classroom> classrooms = classroomRepository.findAll();
//			List<MogaClassroom> mogaClassrooms = new ArrayList<>();
//			for (Classroom classroom : classrooms) {
//				MogaClassroom mogaClassroom = new MogaClassroom(classroom.getId(), classroom.getName(),
//						classroom.getCapacity());
//				mogaClassrooms.add(mogaClassroom);
//			}
//
//			List<String> timeSlots = new ArrayList<>();
//			GeneticAlgorithm ga = new GeneticAlgorithm(lecturers, students, mogaClassrooms, mogaCourses, timeSlots, 100, 1000,
//					0.01);
//			List<ClassSchedule> bestSchedule = ga.run();
//
//			// Print the best schedule
//			for (ClassSchedule cs : bestSchedule) {
////				System.out.println("Course: " + cs.course.name + ", Lecturer: " + cs.lecturer.name + ", Time: "
////						+ cs.timeSlot + ", Classroom: " + cs.classroom.name);
////				for (Student s : cs.students) {
////					System.out.println("\tStudent: " + s.name);
////				}
//			}
			
			
			System.out.println("Start.......");
	        Initialization initialize=new Initialization(userRepository, courseRepository, sectionRepository, classroomRepository);       
	        initialize.readInput();
			apiResponseDtoBuilder.withStatus(HttpStatus.OK).withMessage("Schedular Started");
		} catch (Exception e) {
			apiResponseDtoBuilder.withStatus(HttpStatus.INTERNAL_SERVER_ERROR)
					.withMessage(Constants.SOMETHING_WENT_WRONG);
		}
		return apiResponseDtoBuilder.build();
	}

}
