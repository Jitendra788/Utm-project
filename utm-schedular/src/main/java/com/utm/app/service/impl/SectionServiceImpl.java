package com.utm.app.service.impl;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import javax.validation.Valid;

import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.utm.app.constants.Constants;
import com.utm.app.dto.ApiResponseDto.ApiResponseDtoBuilder;
import com.utm.app.dto.SectionDetailDto;
import com.utm.app.dto.SectionDto;
import com.utm.app.dto.VenueDto;
import com.utm.app.mapper.CustomMapper;
import com.utm.app.model.Classroom;
import com.utm.app.model.Course;
import com.utm.app.model.Section;
import com.utm.app.model.User;
import com.utm.app.model.Venue;
import com.utm.app.repository.ClassroomRepository;
import com.utm.app.repository.CourseRepository;
import com.utm.app.repository.SectionRepository;
import com.utm.app.repository.UserRepository;
import com.utm.app.repository.VenueRepository;
import com.utm.app.service.ICourseService;
import com.utm.app.service.ISectionService;
import com.utm.app.utility.Utility;

@Service
public class SectionServiceImpl implements ISectionService {

	private static final Logger logger = LogManager.getLogger(SectionServiceImpl.class);

	@Autowired
	private CustomMapper customMapper;
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private SectionRepository sectionRepository;
	@Autowired
	private VenueRepository venueRepository;
	@Autowired
	private CourseRepository courseRepository;
	@Autowired
	private ClassroomRepository classroomRepository;

	@Override
	public void addSection(SectionDto sectionDto, ApiResponseDtoBuilder apiResponseDtoBuilder) {
		try {
			User user = Utility.getSessionUser(userRepository);
			if (user.getRole() == 1 || user.getRole() == 0) {
				Section section = customMapper.sectionDtoToSection(sectionDto);
				section.setCreatedAt(new Date());
				section.setUserId(user.getId());
				save(section);
				apiResponseDtoBuilder.withMessage(Constants.SECTION_ADD_SUCCESSFULLY).withStatus(HttpStatus.OK)
						.withData(section);
				logger.info("addSection : Section added successfully");
			} else {
				apiResponseDtoBuilder.withMessage(Constants.UNAUTHORIZED).withStatus(HttpStatus.OK);
				logger.info("addSection : Unauthorized access");
			}
		} catch (Exception e) {
			logger.info("addSection : Error is " + e.getMessage());
			apiResponseDtoBuilder.withMessage(Constants.SOMETHING_WENT_WRONG)
					.withStatus(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@Override
	public void save(Section section) {
		sectionRepository.save(section);
	}

	@Override
	public ApiResponseDtoBuilder getSectionById(long id, ApiResponseDtoBuilder apiResponseDtoBuilder) {
		Optional<Section> section = sectionRepository.findById(id);
		if (section.isPresent()) {
			apiResponseDtoBuilder.withMessage(Constants.SUCCESS).withStatus(HttpStatus.OK).withData(section.get());
		} else {
			apiResponseDtoBuilder.withMessage(Constants.FAIL).withStatus(HttpStatus.NOT_FOUND);
		}
		return apiResponseDtoBuilder;

	}

	@Override
	public void changeSectionStatusBySectionId(Long courseId, ApiResponseDtoBuilder apiResponseDtoBuilder) {
		try {
			Optional<Section> section = sectionRepository.findById(courseId);
			if (section.isPresent()) {

				apiResponseDtoBuilder.withMessage(Constants.SUCCESS).withStatus(HttpStatus.OK);
			} else {
				apiResponseDtoBuilder.withMessage(Constants.FAIL).withStatus(HttpStatus.NOT_FOUND);
			}
		} catch (Exception e) {
			logger.info("changeSectionStatusBySectionId : Error is " + e.getMessage());
			apiResponseDtoBuilder.withMessage(Constants.SOMETHING_WENT_WRONG)
					.withStatus(HttpStatus.INTERNAL_SERVER_ERROR);
		}

	}

	@Override
	public ApiResponseDtoBuilder searchFilter(String keyword, int limit, int pageSize,
			ApiResponseDtoBuilder apiResponseDtoBuilder) {
		try {
			sectionRepository.searchSection(keyword, limit, pageSize, apiResponseDtoBuilder);
			return apiResponseDtoBuilder;

		} catch (Exception e) {
			logger.info("searchFilter : Error is " + e.getMessage());
			return apiResponseDtoBuilder.withMessage(Constants.SOMETHING_WENT_WRONG)
					.withStatus(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@Override
	public void deleteSectionById(long id, ApiResponseDtoBuilder apiResponseDtoBuilder) {
		Optional<Section> section = sectionRepository.findById(id);
		if (section.isPresent()) {
			sectionRepository.deleteById(id);
			apiResponseDtoBuilder.withMessage(Constants.SECTION_DELETED_SUCCESSFULLY).withStatus(HttpStatus.OK)
					.withData(section);
		} else {
			apiResponseDtoBuilder.withMessage(Constants.FAIL).withStatus(HttpStatus.NOT_FOUND);
		}

	}

	@Override
	public void updateSection(@Valid SectionDto sectionDto, long id, ApiResponseDtoBuilder apiResponseDtoBuilder) {
		User user = Utility.getSessionUser(userRepository);
		if (user.getRole() == 1 || user.getRole() == 0) {
			Optional<Section> section = sectionRepository.findById(id);
			if (section.isPresent()) {
				section.get().setName(sectionDto.getName());
				section.get().setCapacity(sectionDto.getCapacity());
				section.get().setAvailableSpace(sectionDto.getAvailableSpace());
				save(section.get());
				apiResponseDtoBuilder.withMessage(Constants.SECTION_UPDATED_SUCCESSFULLY).withStatus(HttpStatus.OK)
						.withData(section);
			} else {
				apiResponseDtoBuilder.withMessage(Constants.FAIL).withStatus(HttpStatus.NOT_FOUND);

			}
		} else {
			apiResponseDtoBuilder.withMessage(Constants.UNAUTHORIZED).withStatus(HttpStatus.UNAUTHORIZED);

		}

	}

	@Override
	public void addVenue(VenueDto venueDto, ApiResponseDtoBuilder apiResponseDtoBuilder) {
		User user = Utility.getSessionUser(userRepository);
		if (user.getRole() == 1 || user.getRole() == 0) {
			Venue venue = customMapper.venueDtoTOVenue(venueDto);
			venue.setCreatedAt(new Date());
			venue.setSectionId(venueDto.getSectionId());
			save(venue);
			apiResponseDtoBuilder.withMessage(Constants.VENUE_ADD_SUCCESSFULLY).withStatus(HttpStatus.OK)
					.withData(venue);
		} else {
			apiResponseDtoBuilder.withMessage(Constants.UNAUTHORIZED).withStatus(HttpStatus.OK);
		}

	}

	@Override
	public ApiResponseDtoBuilder getVenueById(long id, ApiResponseDtoBuilder apiResponseDtoBuilder) {
		Optional<Venue> venue = venueRepository.findById(id);
		if (venue.isPresent()) {

			apiResponseDtoBuilder.withMessage(Constants.SUCCESS).withStatus(HttpStatus.OK).withData(venue);
		} else {
			apiResponseDtoBuilder.withMessage(Constants.FAIL).withStatus(HttpStatus.NOT_FOUND);
		}
		return apiResponseDtoBuilder;

	}

	@Override
	public ApiResponseDtoBuilder vanuegetbySectinId(long sectionId, ApiResponseDtoBuilder apiResponseDtoBuilder) {
		List<Venue> venueList = venueRepository.findBySectionId(sectionId);
		if (!venueList.isEmpty()) {
			apiResponseDtoBuilder.withMessage(Constants.SUCCESS).withStatus(HttpStatus.OK).withData(venueList);
		} else {
			apiResponseDtoBuilder.withMessage(Constants.FAIL).withStatus(HttpStatus.NOT_FOUND);
		}
		return apiResponseDtoBuilder;
	}

	@Override
	public void save(Venue venue) {
		venueRepository.save(venue);
	}

	@Override
	public List<Section> getSectionByLecturerId(Long id) {
		return sectionRepository.findByLecturerId(id);
	}

	@Override
	public void getSectionDetailsById(long id, ApiResponseDtoBuilder apiResponseDtoBuilder) {
		try {
			Optional<Section> section = sectionRepository.findById(id);
			if (section.isPresent()) {
				SectionDetailDto sectionDetailDto = customMapper.sectionToSectionDetailDto(section.get());
				if(sectionDetailDto.getCourseId() != null) {
					Optional<Course> course = courseRepository.findById(sectionDetailDto.getCourseId());
					if(course.isPresent()) {
						sectionDetailDto.setCourseName(course.get().getName());
					}
				}
				if(sectionDetailDto.getClassroomId() != null) {
					Optional<Classroom> classroom = classroomRepository.findById(sectionDetailDto.getClassroomId());
					if(classroom.isPresent()) {
						sectionDetailDto.setClassroomName(classroom.get().getName());
					}
				}
				apiResponseDtoBuilder.withMessage(Constants.SUCCESS).withStatus(HttpStatus.OK).withData(sectionDetailDto);
			} else {
				apiResponseDtoBuilder.withMessage(Constants.FAIL).withStatus(HttpStatus.NOT_FOUND);
			}
		} catch (Exception e) {
			apiResponseDtoBuilder.withMessage(Constants.SOMETHING_WENT_WRONG)
					.withStatus(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
