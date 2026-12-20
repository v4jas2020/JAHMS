package com.jahms.models;

import java.time.LocalDateTime;
import java.time.LocalDate;

public record Member (
    String notes,
    LocalDateTime lastRegistered,
    String name,
    String memberKey,
    LocalDate joinedOn

) {}
