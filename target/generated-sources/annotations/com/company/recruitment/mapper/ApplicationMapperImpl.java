package com.company.recruitment.mapper;

import com.company.recruitment.dto.ApplicationDto;
import com.company.recruitment.entity.Application;
import com.company.recruitment.entity.Job;
import com.company.recruitment.entity.User;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-15T20:41:41+0530",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.43.0.v20250819-1513, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class ApplicationMapperImpl implements ApplicationMapper {

    @Override
    public ApplicationDto toDto(Application application) {
        if ( application == null ) {
            return null;
        }

        ApplicationDto.ApplicationDtoBuilder applicationDto = ApplicationDto.builder();

        applicationDto.jobId( applicationJobId( application ) );
        applicationDto.jobTitle( applicationJobTitle( application ) );
        applicationDto.candidateId( applicationCandidateId( application ) );
        applicationDto.candidateName( candidateFullName( application.getCandidate() ) );
        applicationDto.candidateEmail( applicationCandidateEmail( application ) );
        applicationDto.resumeUrl( application.getResumePath() );
        applicationDto.notes( application.getRecruiterNotes() );
        applicationDto.appliedAt( application.getCreatedAt() );
        applicationDto.coverLetter( application.getCoverLetter() );
        applicationDto.id( application.getId() );
        applicationDto.rating( application.getRating() );
        applicationDto.stage( application.getStage() );
        applicationDto.updatedAt( application.getUpdatedAt() );

        return applicationDto.build();
    }

    private UUID applicationJobId(Application application) {
        if ( application == null ) {
            return null;
        }
        Job job = application.getJob();
        if ( job == null ) {
            return null;
        }
        UUID id = job.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String applicationJobTitle(Application application) {
        if ( application == null ) {
            return null;
        }
        Job job = application.getJob();
        if ( job == null ) {
            return null;
        }
        String title = job.getTitle();
        if ( title == null ) {
            return null;
        }
        return title;
    }

    private UUID applicationCandidateId(Application application) {
        if ( application == null ) {
            return null;
        }
        User candidate = application.getCandidate();
        if ( candidate == null ) {
            return null;
        }
        UUID id = candidate.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String applicationCandidateEmail(Application application) {
        if ( application == null ) {
            return null;
        }
        User candidate = application.getCandidate();
        if ( candidate == null ) {
            return null;
        }
        String email = candidate.getEmail();
        if ( email == null ) {
            return null;
        }
        return email;
    }
}
