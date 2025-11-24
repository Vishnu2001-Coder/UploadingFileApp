package com.example.FileManager.FileUploadSpring.GuiController;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class GuiController {
    @GetMapping("/Uploader")                   // html file name
    public String uploader() {
        return "Uploader";
    }
}

