package com.utm.app.mapper;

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
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-19T16:22:00+0530",
    comments = "version: 1.2.0.Final, compiler: Eclipse JDT (IDE) 3.33.0.v20230218-1114, environment: Java 17.0.7 (Eclipse Adoptium)"
)
@Component
public class CustomMapperImpl implements CustomMapper {

    @Override
    public User userRequestDtoToUser(UserRequestDto userRequestDto) {
        if ( userRequestDto == null ) {
            return null;
        }

        User user = new User();

        user.setFullName( userRequestDto.getFullName() );
        user.setAddress( userRequestDto.getAddress() );
        user.setEmail( userRequestDto.getEmail() );
        user.setPassword( userRequestDto.getPassword() );
        user.setMobileNumber( userRequestDto.getMobileNumber() );
        user.setRole( userRequestDto.getRole() );

        return user;
    }

    @Override
    public Course courseDtoTOCourse(CourseDto courseDto) {
        if ( courseDto == null ) {
            return null;
        }

        Course course = new Course();

        course.setName( courseDto.getName() );
        course.setCode( courseDto.getCode() );
        course.setDuration( courseDto.getDuration() );
        course.setStatus( courseDto.getStatus() );

        return course;
    }

    @Override
    public Section sectionDtoToSection(SectionDto sectionDto) {
        if ( sectionDto == null ) {
            return null;
        }

        Section section = new Section();

        section.setName( sectionDto.getName() );
        section.setCourseId( sectionDto.getCourseId() );
        section.setCapacity( sectionDto.getCapacity() );
        section.setAvailableSpace( sectionDto.getAvailableSpace() );
        section.setTime( sectionDto.getTime() );
        section.setLecturerId( sectionDto.getLecturerId() );

        return section;
    }

    @Override
    public Venue venueDtoTOVenue(VenueDto venueDto) {
        if ( venueDto == null ) {
            return null;
        }

        Venue venue = new Venue();

        venue.setName( venueDto.getName() );
        venue.setSectionId( venueDto.getSectionId() );
        venue.setTime( venueDto.getTime() );

        return venue;
    }

    @Override
    public List<UserListResponseDto> userListToUserListResponseDtoList(List<User> userList) {
        if ( userList == null ) {
            return null;
        }

        List<UserListResponseDto> list = new ArrayList<UserListResponseDto>( userList.size() );
        for ( User user : userList ) {
            list.add( userToUserListResponseDto( user ) );
        }

        return list;
    }

    @Override
    public List<UserResponseDto> userListToUserResponseDtoList(List<User> lecturers) {
        if ( lecturers == null ) {
            return null;
        }

        List<UserResponseDto> list = new ArrayList<UserResponseDto>( lecturers.size() );
        for ( User user : lecturers ) {
            list.add( userToUserResponseDto( user ) );
        }

        return list;
    }

    @Override
    public List<SectionListResponseDto> sectionListToSectionListResponseDto(List<Section> dataList) {
        if ( dataList == null ) {
            return null;
        }

        List<SectionListResponseDto> list = new ArrayList<SectionListResponseDto>( dataList.size() );
        for ( Section section : dataList ) {
            list.add( sectionToSectionListResponseDto( section ) );
        }

        return list;
    }

    @Override
    public SectionDetailDto sectionToSectionDetailDto(Section section) {
        if ( section == null ) {
            return null;
        }

        SectionDetailDto sectionDetailDto = new SectionDetailDto();

        sectionDetailDto.setId( section.getId() );
        sectionDetailDto.setName( section.getName() );
        sectionDetailDto.setCourseId( section.getCourseId() );
        sectionDetailDto.setTime( section.getTime() );
        sectionDetailDto.setLecturerId( section.getLecturerId() );
        sectionDetailDto.setClassroomId( section.getClassroomId() );
        sectionDetailDto.setCapacity( section.getCapacity() );
        sectionDetailDto.setAvailableSpace( section.getAvailableSpace() );

        return sectionDetailDto;
    }

    protected UserListResponseDto userToUserListResponseDto(User user) {
        if ( user == null ) {
            return null;
        }

        UserListResponseDto userListResponseDto = new UserListResponseDto();

        userListResponseDto.setEmail( user.getEmail() );
        userListResponseDto.setVerify( user.getVerify() );
        userListResponseDto.setId( user.getId() );
        userListResponseDto.setCreatedAt( user.getCreatedAt() );
        userListResponseDto.setUpdatedAt( user.getUpdatedAt() );
        userListResponseDto.setFullName( user.getFullName() );
        userListResponseDto.setMobileNumber( user.getMobileNumber() );
        userListResponseDto.setAddress( user.getAddress() );
        if ( user.getActive() != null ) {
            userListResponseDto.setActive( user.getActive() );
        }
        userListResponseDto.setRole( user.getRole() );

        return userListResponseDto;
    }

    protected UserResponseDto userToUserResponseDto(User user) {
        if ( user == null ) {
            return null;
        }

        UserResponseDto userResponseDto = new UserResponseDto();

        userResponseDto.setId( user.getId() );
        userResponseDto.setFullName( user.getFullName() );

        return userResponseDto;
    }

    protected SectionListResponseDto sectionToSectionListResponseDto(Section section) {
        if ( section == null ) {
            return null;
        }

        SectionListResponseDto sectionListResponseDto = new SectionListResponseDto();

        sectionListResponseDto.setId( section.getId() );
        sectionListResponseDto.setCreatedAt( section.getCreatedAt() );
        sectionListResponseDto.setUpdatedAt( section.getUpdatedAt() );
        sectionListResponseDto.setName( section.getName() );
        sectionListResponseDto.setCourseId( section.getCourseId() );
        sectionListResponseDto.setTime( section.getTime() );
        sectionListResponseDto.setLecturerId( section.getLecturerId() );
        sectionListResponseDto.setClassroomId( section.getClassroomId() );
        sectionListResponseDto.setCapacity( section.getCapacity() );
        sectionListResponseDto.setAvailableSpace( section.getAvailableSpace() );

        return sectionListResponseDto;
    }
}
