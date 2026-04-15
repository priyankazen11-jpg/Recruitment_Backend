package com.company.recruitment.mapper;

import com.company.recruitment.dto.ExperienceDto;
import com.company.recruitment.dto.ExperienceRequest;
import com.company.recruitment.entity.Experience;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-15T20:41:41+0530",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.43.0.v20250819-1513, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class ExperienceMapperImpl implements ExperienceMapper {

    @Override
    public ExperienceDto toDto(Experience experience) {
        if ( experience == null ) {
            return null;
        }

        ExperienceDto.ExperienceDtoBuilder experienceDto = ExperienceDto.builder();

        experienceDto.company( experience.getCompany() );
        experienceDto.current( experience.isCurrent() );
        experienceDto.description( experience.getDescription() );
        experienceDto.endDate( experience.getEndDate() );
        experienceDto.id( experience.getId() );
        experienceDto.location( experience.getLocation() );
        experienceDto.startDate( experience.getStartDate() );
        experienceDto.title( experience.getTitle() );

        return experienceDto.build();
    }

    @Override
    public Experience toEntity(ExperienceRequest experienceRequest) {
        if ( experienceRequest == null ) {
            return null;
        }

        Experience.ExperienceBuilder experience = Experience.builder();

        experience.company( experienceRequest.getCompany() );
        experience.current( experienceRequest.isCurrent() );
        experience.description( experienceRequest.getDescription() );
        experience.endDate( experienceRequest.getEndDate() );
        experience.location( experienceRequest.getLocation() );
        experience.startDate( experienceRequest.getStartDate() );
        experience.title( experienceRequest.getTitle() );

        return experience.build();
    }
}
