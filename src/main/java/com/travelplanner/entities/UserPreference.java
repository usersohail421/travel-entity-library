package com.travelplanner.entities;

import com.travelplanner.enums.Theme;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "user_preferences")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserPreference {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "preference_id")
    private Long preferenceId;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(name = "preferred_currency", length = 3)
    private String preferredCurrency = "INR";

    @Column(name = "preferred_language", length = 5)
    private String preferredLanguage = "en";

    @Column(name = "notification_email")
    private Boolean notificationEmail = true;

    @Column(name = "notification_push")
    private Boolean notificationPush = true;

    @Column(name = "notification_sms")
    private Boolean notificationSms = false;

    @Enumerated(EnumType.STRING)
    private Theme theme = Theme.LIGHT;

    @Column(name = "date_format", length = 20)
    private String dateFormat = "DD/MM/YYYY";

    @Column(length = 50)
    private String timezone = "Asia/Kolkata";

}