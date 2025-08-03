package com.utm.app.service;

import java.util.List;

import javax.validation.Valid;

import org.springframework.stereotype.Service;

import com.utm.app.dto.ApiResponseDto.ApiResponseDtoBuilder;
import com.utm.app.dto.SectionDto;
import com.utm.app.dto.SectionFilterDto;
import com.utm.app.dto.VenueDto;
import com.utm.app.model.Section;
import com.utm.app.model.Venue;

@Service
public interface ISectionService {
	void addSection(SectionDto sectionDto, ApiResponseDtoBuilder apiResponseDtoBuilder);

	void save(Section section);

	ApiResponseDtoBuilder getSectionById(long id, ApiResponseDtoBuilder apiResponseDtoBuilder);

	void changeSectionStatusBySectionId(Long sectionId, ApiResponseDtoBuilder apiResponseDtoBuilder);

	ApiResponseDtoBuilder searchFilter(String keyword, int limit, int page,
			ApiResponseDtoBuilder apiResponseDtoBuilder);

	void deleteSectionById(long id, ApiResponseDtoBuilder apiResponseDtoBuilder);

	void updateSection(@Valid SectionDto sectionDto, long id, ApiResponseDtoBuilder apiResponseDtoBuilder);

	void addVenue(VenueDto venueDto, ApiResponseDtoBuilder apiResponseDtoBuilder);

	void save(Venue venue);

	ApiResponseDtoBuilder getVenueById(long id, ApiResponseDtoBuilder apiResponseDtoBuilder);

	ApiResponseDtoBuilder vanuegetbySectinId(long sectionId, ApiResponseDtoBuilder apiResponseDtoBuilder);

	List<Section> getSectionByLecturerId(Long id);

	void getSectionDetailsById(long id, ApiResponseDtoBuilder apiResponseDtoBuilder);

}
