package com.thymeleaf.demo.controller;

import java.util.ArrayList;
import java.util.Arrays;
// import org.springframework.scheduling.config.Task;
import java.util.List;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

// import org.springframework.http.HttpStatus;
// import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;

import com.thymeleaf.demo.dao.StuntingDao;
import com.thymeleaf.demo.model.Student;
import com.thymeleaf.demo.model.TaskModel;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
// import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
// import org.springframework.web.bind.annotation.RequestParam;

import com.thymeleaf.demo.service.StuntingService;



@Controller
public class TaskController {

    private Logger logger = LogManager.getLogger(TaskController.class);

    private static List<TaskModel> daftarTugas = new ArrayList<>(Arrays.asList(
        new TaskModel("Belajar Spring Boot", true),
        new TaskModel("Belajar Thymeleaf", false),
        new TaskModel("Bikin Project Keren", false)
    ));

    @Autowired
    StuntingService stuntingService;

    @Autowired
    StuntingDao dao;

    @GetMapping("/tasks")
    public String listTasks(Model model) {
        model.addAttribute("tasks", daftarTugas);

        //add daftar kosong
        model.addAttribute("newTask", new TaskModel("", false));

        return "task-list"; // Mengarah ke task-list.html
    }

    @PostMapping("/tasks/add")
    public String addTasks(@ModelAttribute("newTask") TaskModel task, RedirectAttributes ra) {

        // task.setSelesai(false);
       
        daftarTugas.add(task);

        ra.addFlashAttribute("message", "Tugas Baru Berhasil Ditambahkan");
        ra.addFlashAttribute("messageType", "success");

        return "redirect:/tasks";
    }

    @GetMapping("/tasks/delete/{index}")
    public String deleteTask(@PathVariable("index") int index, RedirectAttributes ra) {
        if (index >= 0 && index < daftarTugas.size()) {
            daftarTugas.remove(index);
            ra.addFlashAttribute("message", "Tugas telah berhasil dihapus.");
            ra.addFlashAttribute("messageType", "danger"); // Warna merah untuk hapus
        }
        return "redirect:/tasks";
    }

    @GetMapping("/tasks/edit/{index}")
    public String showEditForm(@PathVariable("index") int index, Model model) {
        if (index >= 0 && index < daftarTugas.size()) {
            TaskModel task = daftarTugas.get(index);
            model.addAttribute("task", task);
            model.addAttribute("index", index);
            return "task-edit"; // Kita akan buat file task-edit.html
        }
        return "redirect:/tasks";
    }
    
    @PostMapping("/tasks/edit/{index}")
    public String updateTask(@PathVariable("index") int index, @ModelAttribute("task") TaskModel task, RedirectAttributes ra) {
        if (index >= 0 && index < daftarTugas.size()) {
            daftarTugas.set(index, task);
            ra.addFlashAttribute("message", "Perubahan tugas berhasil disimpan.");
            ra.addFlashAttribute("messageType", "info"); // Warna biru untuk update
        }
        return "redirect:/tasks";
    }

    @GetMapping("/tasks/getStudent")
    public String getStudent(
        @RequestParam(required = false) Integer kelas,
        @RequestParam(required = false) String jenisKelamin,
        Model model) throws Exception {

        logger.info("Starting getStudent with param, Kelas {}, JenisKelamin {}, page {}, limit {}", kelas, jenisKelamin);

        List<Student> response = new ArrayList<>();

        response = stuntingService.getAllStudents(kelas, jenisKelamin);

        if(kelas != null && kelas.toString().isEmpty()){
            kelas = null;
        }

        if(jenisKelamin != null && jenisKelamin.isEmpty()){
            jenisKelamin = null;
        }

        model.addAttribute("studentList", response);

        // Kirim filter agar tetap terpilih di form & pagination link
        model.addAttribute("selectedKelas", kelas);
        model.addAttribute("selectedJK", jenisKelamin);

        return "student-list";

    }
    


}
