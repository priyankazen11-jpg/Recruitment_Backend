package com.company.recruitment.mapper;

import com.company.recruitment.dto.EducationDto;
import com.company.recruitment.dto.EducationRequest;
import com.company.recruitment.entity.Education;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-15T20:41:41+0530",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.43.0.v20250819-1513, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class EducationMapperImpl implements EducationMapper {

    @Override
    public EducationDto toDto(Education education) {
        if ( education == null ) {
            return null;
        }

        EducationDto.EducationDtoBuilder educationDto = EducationDto.builder();

        educationDto.degree( education.getDegree() );
        educationDto.endDate( education.getEndDate() );
        educationDto.fieldOfStudy( education.getFieldOfStudy() );
        educationDto.grade( education.getGrade() );
        educationDto.id( education.getId() );
        educationDto.institution( education.getInstitution() );
        educationDto.startDate( education.getStartDate() );

        return educationDto.build();
    }

    @Override
    public Education toEntity(EducationRequest educationRequest) {
        if ( educationRequest == null ) {
            return null;
        }

        Education.EducationBuilder education = Education.builder();

        education.degree( educationRequest.getDegree() );
        education.endDate( educationRequest.getEndDate() );
        education.fieldOfStudy( educationRequest.getFieldOfStudy() );
        education.grade( educationRequest.getGrade() );
        education.institution( educationRequest.getInstitution() );
        education.startDate( educationRequest.getStartDate() );

        return education.build();
    }
}
