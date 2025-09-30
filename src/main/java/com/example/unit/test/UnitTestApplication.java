package com.example.unit.test;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class UnitTestApplication {

	public static void main(String[] args) {
		SpringApplication.run(UnitTestApplication.class, args);
	}

    public int add(int a, int b) {
        int z = a + b;
        return z;
    }

}

//echo "# lab4web" >> README.md
//git init
//git add README.md
//git commit -m "first commit"
//git branch -M main
//git remote add origin https://github.com/sumankhadayat1234/lab4web.git
//git push -u origin main

