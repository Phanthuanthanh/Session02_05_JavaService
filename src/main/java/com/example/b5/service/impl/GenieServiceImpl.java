package com.example.b5.service.impl;

import com.example.b5.model.entity.*;
import com.example.b5.service.GenieService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class GenieServiceImpl implements GenieService {
    private final AtomicInteger wishCounter = new AtomicInteger(0);
    private final List<WishLog> history = new ArrayList<>();
    private final int MAX_WISHES = 3;

    private void checkLimit(String wishType, String details) {
        if (wishCounter.get() >= MAX_WISHES) {
            history.add(new WishLog(wishType, details, "REJECTED", "Thần đèn đã hết lượt ước", LocalDateTime.now()));
            throw new IllegalStateException("Thần đèn đã hết lượt ước!");
        }
    }

    @Override
    public String makeJobWish(JobWish wish) {
        checkLimit("Ước Việc Làm", "Công việc: " + wish.getTitle());
        if (wish.getExpectedSalary() != null && wish.getExpectedSalary() > 1000000) {
            history.add(new WishLog("Ước Việc Làm", "Công việc: " + wish.getTitle(), "REJECTED", "Ước quá giàu là không hợp lệ", LocalDateTime.now()));
            throw new IllegalArgumentException("Ước rằng bạn giàu có là một điều ước không hợp lệ, thần đèn chỉ có thể giúp bạn tìm việc tốt hơn");
        }
        wishCounter.incrementAndGet();
        String result = "Thần đèn đã tạo thành công công việc: " + wish.getTitle();
        history.add(new WishLog("Ước Việc Làm", "Công việc: " + wish.getTitle(), "SUCCESS", result, LocalDateTime.now()));
        return result;
    }

    @Override
    public String makeAppearanceWish(AppearanceWish wish) {
        checkLimit("Ước Ngoại Hình", "Tóc: " + wish.getHairStyle());
        wishCounter.incrementAndGet();
        String result = "Úm ba la! Ngoại hình thay đổi: Chiều cao " + wish.getHeight() + ", tóc " + wish.getHairStyle();
        history.add(new WishLog("Ước Ngoại Hình", "Tóc: " + wish.getHairStyle(), "SUCCESS", result, LocalDateTime.now()));
        return result;
    }

    @Override
    public String makeWisdomWish() {
        checkLimit("Ước Lời Khuyên", "Xin lời khuyên ngẫu nhiên");
        wishCounter.incrementAndGet();
        String[] wisdoms = {
                "Hãy làm việc chăm chỉ, vận may sẽ đến.",
                "Code không bug là code không tồn tại.",
                "Muốn đi nhanh hãy đi một mình, muốn đi xa hãy tắt nguồn đi ngủ."
        };
        String result = wisdoms[new Random().nextInt(wisdoms.length)];
        history.add(new WishLog("Ước Lời Khuyên", "Xin lời khuyên ngẫu nhiên", "SUCCESS", result, LocalDateTime.now()));
        return result;
    }

    @Override
    public List<WishLog> getHistory() {
        return history;
    }
}