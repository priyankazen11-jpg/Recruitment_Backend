package com.company.recruitment.mapper;

import com.company.recruitment.dto.JobDto;
import com.company.recruitment.dto.JobRequest;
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
public class JobMapperImpl implements JobMapper {

    @Override
    public JobDto toDto(Job job) {
        if ( job == null ) {
            return null;
        }

        JobDto.JobDtoBuilder jobDto = JobDto.builder();

        jobDto.recruiterName( recruiterFullName( job.getRecruiter() ) );
        jobDto.recruiterId( jobRecruiterId( job ) );
        jobDto.applicationCount( applicationListSize( job.getApplications() ) );
        jobDto.createdAt( job.getCreatedAt() );
        jobDto.deadline( job.getDeadline() );
        jobDto.department( job.getDepartment() );
        jobDto.description( job.getDescription() );
        jobDto.employmentType( job.getEmploymentType() );
        jobDto.experienceLevel( job.getExperienceLevel() );
        jobDto.id( job.getId() );
        jobDto.location( job.getLocation() );
        jobDto.requiredSkills( job.getRequiredSkills() );
        jobDto.salaryMax( job.getSalaryMax() );
        jobDto.salaryMin( job.getSalaryMin() );
        jobDto.status( job.getStatus() );
        jobDto.title( job.getTitle() );
        jobDto.updatedAt( job.getUpdatedAt() );

        return jobDto.build();
    }

    @Override
    public Job toEntity(JobRequest jobRequest) {
        if ( jobRequest == null ) {
            return null;
        }

        Job.JobBuilder job = Job.builder();

        job.deadline( jobRequest.getDeadline() );
        job.department( jobRequest.getDepartment() );
        job.description( jobRequest.getDescription() );
        job.employmentType( jobRequest.getEmploymentType() );
        job.experienceLevel( jobRequest.getExperienceLevel() );
        job.location( jobRequest.getLocation() );
        job.requiredSkills( jobRequest.getRequiredSkills() );
        job.salaryMax( jobRequest.getSalaryMax() );
        job.salaryMin( jobRequest.getSalaryMin() );
        job.title( jobRequest.getTitle() );

        return job.build();
    }

    private UUID jobRecruiterId(Job job) {
        if ( job == null ) {
            return null;
        }
        User recruiter = job.getRecruiter();
        if ( recruiter == null ) {
            return null;
        }
        UUID id = recruiter.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }
}
