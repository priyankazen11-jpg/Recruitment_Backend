package com.company.recruitment.mapper;

import com.company.recruitment.dto.NotificationDto;
import com.company.recruitment.entity.Notification;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-15T20:41:41+0530",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.43.0.v20250819-1513, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class NotificationMapperImpl implements NotificationMapper {

    @Override
    public NotificationDto toDto(Notification notification) {
        if ( notification == null ) {
            return null;
        }

        NotificationDto.NotificationDtoBuilder notificationDto = NotificationDto.builder();

        notificationDto.createdAt( notification.getCreatedAt() );
        notificationDto.id( notification.getId() );
        notificationDto.link( notification.getLink() );
        notificationDto.message( notification.getMessage() );
        notificationDto.readStatus( notification.isReadStatus() );
        notificationDto.title( notification.getTitle() );
        notificationDto.type( notification.getType() );

        return notificationDto.build();
    }
}
