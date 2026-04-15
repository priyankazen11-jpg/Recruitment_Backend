package com.company.recruitment.mapper;

import com.company.recruitment.dto.InterviewDto;
import com.company.recruitment.entity.Application;
import com.company.recruitment.entity.Interview;
import com.company.recruitment.entity.Job;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-15T20:41:40+0530",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.43.0.v20250819-1513, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class InterviewMapperImpl implements InterviewMapper {

    @Override
    public InterviewDto toDto(Interview interview) {
        if ( interview == null ) {
            return null;
        }

        InterviewDto.InterviewDtoBuilder interviewDto = InterviewDto.builder();

        interviewDto.applicationId( interviewApplicationId( interview ) );
        interviewDto.jobTitle( interviewApplicationJobTitle( interview ) );
        interviewDto.candidateName( applicationCandidateName( interview.getApplication() ) );
        interviewDto.createdAt( interview.getCreatedAt() );
        interviewDto.duration( interview.getDuration() );
        interviewDto.feedback( interview.getFeedback() );
        interviewDto.id( interview.getId() );
        interviewDto.interviewRating( interview.getInterviewRating() );
        interviewDto.interviewType( interview.getInterviewType() );
        interviewDto.interviewerEmail( interview.getInterviewerEmail() );
        interviewDto.interviewerName( interview.getInterviewerName() );
        interviewDto.location( interview.getLocation() );
        interviewDto.meetingLink( interview.getMeetingLink() );
        interviewDto.scheduledAt( interview.getScheduledAt() );
        interviewDto.status( interview.getStatus() );

        return interviewDto.build();
    }

    private UUID interviewApplicationId(Interview interview) {
        if ( interview == null ) {
            return null;
        }
        Application application = interview.getApplication();
        if ( application == null ) {
            return null;
        }
        UUID id = application.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String interviewApplicationJobTitle(Interview interview) {
        if ( interview == null ) {
            return null;
        }
        Application application = interview.getApplication();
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
}
