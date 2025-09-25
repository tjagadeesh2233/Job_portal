package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;


import java.util.List;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.ContentDisposition;

@RestController
@RequestMapping("/api")
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;
    
    @Autowired
    private ApplicationRepository applicationRepository;
    

    @PostMapping("/apply")
    public Application applyForJob(@RequestParam("jobId") Long jobId,
                                   @RequestParam("name") String name,
                                   @RequestParam("email") String email,
                                   @RequestParam("phone") String phone,
                                   @RequestParam("cv") MultipartFile cv) {
        Application application = new Application();
        application.setJobId(jobId);
        application.setName(name);
        application.setEmail(email);
        application.setPhone(phone);

        return applicationService.applyForJob(application, cv);
    }

    @GetMapping("/applications/{jobId}")
    public List<Application> getApplications(@PathVariable Long jobId) {
        return applicationService.getApplicationsForJob(jobId);
    }
    
    @GetMapping("/applications/{applicationId}/cv")
    public ResponseEntity<byte[]> downloadCV(@PathVariable Long applicationId) {
        Application app = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        byte[] cv = app.getCv();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        headers.setContentDisposition(ContentDisposition
                .attachment()
                .filename("cv_" + app.getName() + ".pdf")
                .build());

        return new ResponseEntity<>(cv, headers, HttpStatus.OK);
    }

}
