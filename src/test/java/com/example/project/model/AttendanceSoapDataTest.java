package com.example.project.model;

.example.project.model;

import com.example.project.model.AttendanceSoapData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AttendanceSoapDataTest {

    @Mock
    private DateTimeFormatter formatter;

    @InjectMocks
    private AttendanceSoapData attendanceSoapData;

    @BeforeEach
    void setup() {
        attendanceSoapData = new AttendanceSoapData();
    }

    @Test
    void testGetUserId() {
        // Arrange
        attendanceSoapData.setUserId("testUser");

        // Act
        String result = attendanceSoapData.getUserId();

        // Assert
        assertThat(result).isEqualTo("testUser");
    }

    @Test
    void testGetUserIdNull() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> attendanceSoapData.getUserId());
    }

    @Test
    void testGetUserName() {
        // Arrange
        attendanceSoapData.setUserName("testUser");

        // Act
        String result = attendanceSoapData.getUserName();

        // Assert
        assertThat(result).isEqualTo("testUser");
    }

    @Test
    void testGetUserNameNull() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> attendanceSoapData.getUserName());
    }

    @Test
    void testGetTimeStamp() {
        // Arrange
        attendanceSoapData.setTimeStamp("2025-11-25T10:41:50");

        // Act
        String result = attendanceSoapData.getTimeStamp();

        // Assert
        assertThat(result).isEqualTo("2025-11-25T10:41:50");
    }

    @Test
    void testGetTimeStampNull() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> attendanceSoapData.getTimeStamp());
    }

    @Test
    void testGetDirection() {
        // Arrange
        attendanceSoapData.setDirection("testDirection");

        // Act
        String result = attendanceSoapData.getDirection();

        // Assert
        assertThat(result).isEqualTo("testDirection");
    }

    @Test
    void testGetDirectionNull() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> attendanceSoapData.getDirection());
    }

    @Test
    void testGetTimeAsDateTime() {
        // Arrange
        attendanceSoapData.setTimeStamp("2025-11-25T10:41:50");

        // Act
        LocalDateTime result = attendanceSoapData.getTimeAsDateTime();

        // Assert
        assertThat(result).isEqualTo(LocalDateTime.parse("2025-11-25T10:41:50"));
    }

    @Test
    void testGetTimeAsDateTimeNull() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> attendanceSoapData.getTimeAsDateTime());
    }

    @Test
    void testGetTimeAsDateTimeInvalidFormat() {
        // Arrange
        attendanceSoapData.setTimeStamp("invalidFormat");

        // Act and Assert
        assertThrows(DateTimeParseException.class, () -> attendanceSoapData.getTimeAsDateTime());
    }

    @Test
    void testGetTimeOnly() {
        // Arrange
        attendanceSoapData.setTimeStamp("2025-11-25T10:41:50");

        // Act
        String result = attendanceSoapData.getTimeOnly();

        // Assert
        assertThat(result).isEqualTo("10:41");
    }

    @Test
    void testGetTimeOnlyNull() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> attendanceSoapData.getTimeOnly());
    }

    @Test
    void testGetTimeOnlyInvalidFormat() {
        // Arrange
        attendanceSoapData.setTimeStamp("invalidFormat");

        // Act and Assert
        assertThrows(DateTimeParseException.class, () -> attendanceSoapData.getTimeOnly());
    }

    @Test
    void testToString() {
        // Arrange
        attendanceSoapData.setUserId("testUser");
        attendanceSoapData.setTimeStamp("2025-11-25T10:41:50");
        attendanceSoapData.setDirection("testDirection");

        // Act
        String result = attendanceSoapData.toString();

        // Assert
        assertThat(result).isEqualTo("testUser | 2025-11-25T10:41:50 | testDirection");
    }
}