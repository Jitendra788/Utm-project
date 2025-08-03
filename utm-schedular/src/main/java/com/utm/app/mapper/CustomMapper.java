package com.utm.app.mapper;

import java.util.List;

import javax.validation.Valid;

import org.mapstruct.Mapper;

import com.utm.app.dto.CourseDto;
import com.utm.app.dto.SectionDetailDto;
import com.utm.app.dto.SectionDto;
import com.utm.app.dto.SectionListResponseDto;
import com.utm.app.dto.UserListResponseDto;
import com.utm.app.dto.UserRequestDto;
import com.utm.app.dto.UserResponseDto;
import com.utm.app.dto.VenueDto;
import com.utm.app.model.Course;
import com.utm.app.model.Section;
import com.utm.app.model.User;
import com.utm.app.model.Venue;

@Mapper(componentModel = "spring")
public interface CustomMapper {

	User userRequestDtoToUser(UserRequestDto userRequestDto);

	Course courseDtoTOCourse(@Valid CourseDto courseDto);

	Section sectionDtoToSection(@Valid SectionDto sectionDto);

	Venue venueDtoTOVenue(@Valid VenueDto venueDto);

	List<UserListResponseDto> userListToUserListResponseDtoList(List<User> userList);

	List<UserResponseDto> userListToUserResponseDtoList(List<User> lecturers);

	List<SectionListResponseDto> sectionListToSectionListResponseDto(List<Section> dataList);

	SectionDetailDto sectionToSectionDetailDto(Section section);

}