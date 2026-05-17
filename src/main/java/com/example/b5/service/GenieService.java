package com.example.b5.service;

import com.example.b5.model.entity.*;
import java.util.List;

public interface GenieService {
    String makeJobWish(JobWish wish);
    String makeAppearanceWish(AppearanceWish wish);
    String makeWisdomWish();
    List<WishLog> getHistory();
}