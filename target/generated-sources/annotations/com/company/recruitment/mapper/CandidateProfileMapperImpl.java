package com.company.recruitment.mapper;

import com.company.recruitment.dto.CandidateProfileDto;
import com.company.recruitment.dto.EducationDto;
import com.company.recruitment.dto.ExperienceDto;
import com.company.recruitment.entity.CandidateProfile;
import com.company.recruitment.entity.Education;
import com.company.recruitment.entity.Experience;
import com.company.recruitment.entity.User;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-15T20:41:41+0530",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.43.0.v20250819-1513, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class CandidateProfileMapperImpl implements CandidateProfileMapper {

    @Autowired
    private EducationMapper educationMapper;
    @Autowired
    private ExperienceMapper experienceMapper;

    @Override
    public CandidateProfileDto toDto(CandidateProfile candidateProfile) {
        if ( candidateProfile == null ) {
            return null;
        }

        CandidateProfileDto.CandidateProfileDtoBuilder candidateProfileDto = CandidateProfileDto.builder();

        candidateProfileDto.userId( candidateProfileUserId( candidateProfile ) );
        candidateProfileDto.firstName( candidateProfileUserFirstName( candidateProfile ) );
        candidateProfileDto.lastName( candidateProfileUserLastName( candidateProfile ) );
        candidateProfileDto.email( candidateProfileUserEmail( candidateProfile ) );
        candidateProfileDto.phone( candidateProfileUserPhone( candidateProfile ) );
        candidateProfileDto.city( candidateProfile.getCity() );
        candidateProfileDto.country( candidateProfile.getCountry() );
        candidateProfileDto.createdAt( candidateProfile.getCreatedAt() );
        candidateProfileDto.currentCompany( candidateProfile.getCurrentCompany() );
        candidateProfileDto.currentTitle( candidateProfile.getCurrentTitle() );
        candidateProfileDto.educations( educationListToEducationDtoList( candidateProfile.getEducations() ) );
        candidateProfileDto.experienceYears( candidateProfile.getExperienceYears() );
        candidateProfileDto.experiences( experienceListToExperienceDtoList( candidateProfile.getExperiences() ) );
        candidateProfileDto.githubUrl( candidateProfile.getGithubUrl() );
        candidateProfileDto.headline( candidateProfile.getHeadline() );
        candidateProfileDto.id( candidateProfile.getId() );
        candidateProfileDto.linkedinUrl( candidateProfile.getLinkedinUrl() );
        candidateProfileDto.portfolioUrl( candidateProfile.getPortfolioUrl() );
        candidateProfileDto.resumePath( candidateProfile.getResumePath() );
        candidateProfileDto.skills( candidateProfile.getSkills() );
        candidateProfileDto.state( candidateProfile.getState() );
        candidateProfileDto.summary( candidateProfile.getSummary() );
        candidateProfileDto.updatedAt( candidateProfile.getUpdatedAt() );

        return candidateProfileDto.build();
    }

    private UUID candidateProfileUserId(CandidateProfile candidateProfile) {
        if ( candidateProfile == null ) {
            return null;
        }
        User user = candidateProfile.getUser();
        if ( user == null ) {
            return null;
        }
        UUID id = user.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String candidateProfileUserFirstName(CandidateProfile candidateProfile) {
        if ( candidateProfile == null ) {
            return null;
        }
        User user = candidateProfile.getUser();
        if ( user == null ) {
            return null;
        }
        String firstName = user.getFirstName();
        if ( firstName == null ) {
            return null;
        }
        return firstName;
    }

    private String candidateProfileUserLastName(CandidateProfile candidateProfile) {
        if ( candidateProfile == null ) {
            return null;
        }
        User user = candidateProfile.getUser();
        if ( user == null ) {
            return null;
        }
        String lastName = user.getLastName();
        if ( lastName == null ) {
            return null;
        }
        return lastName;
    }

    private String candidateProfileUserEmail(CandidateProfile candidateProfile) {
        if ( candidateProfile == null ) {
            return null;
        }
        User user = candidateProfile.getUser();
        if ( user == null ) {
            return null;
        }
        String email = user.getEmail();
        if ( email == null ) {
            return null;
        }
        return email;
    }

    private String candidateProfileUserPhone(CandidateProfile candidateProfile) {
        if ( candidateProfile == null ) {
            return null;
        }
        User user = candidateProfile.getUser();
        if ( user == null ) {
            return null;
        }
        String phone = user.getPhone();
        if ( phone == null ) {
            return null;
        }
        return phone;
    }

    protected List<EducationDto> educationListToEducationDtoList(List<Education> list) {
        if ( list == null ) {
            return null;
        }

        List<EducationDto> list1 = new ArrayList<EducationDto>( list.size() );
        for ( Education education : list ) {
            list1.add( educationMapper.toDto( education ) );
        }

        return list1;
    }

    protected List<ExperienceDto> experienceListToExperienceDtoList(List<Experience> list) {
        if ( list == null ) {
            return null;
        }

        List<ExperienceDto> list1 = new ArrayList<ExperienceDto>( list.size() );
        for ( Experience experience : list ) {
            list1.add( experienceMapper.toDto( experience ) );
        }

        return list1;
    }
}
