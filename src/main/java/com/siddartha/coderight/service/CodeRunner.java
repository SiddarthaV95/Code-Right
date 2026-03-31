package com.siddartha.coderight.service;

import org.springframework.stereotype.Service;

import java.io.*;

@Service
public class CodeRunner {

    public String runCppCode(String code, String input) throws Exception {

        // create working directory
        File workingDir = new File("runner-temp");
        if (!workingDir.exists()) {
            workingDir.mkdirs();
        }

        // write solution.cpp
        File codeFile = new File(workingDir, "solution.cpp");
        try (FileWriter writer = new FileWriter(codeFile)) {
            writer.write(code);
        }

        // write input.txt
        File inputFile = new File(workingDir, "input.txt");
        try (FileWriter writer = new FileWriter(inputFile)) {
            writer.write(input);
        }

        // docker run command
        ProcessBuilder pb = new ProcessBuilder(
        "docker",
        "run",
        "--rm",
        "--network", "none",
        "--memory", "256m",
        "--cpus", "0.5",
        "-v", workingDir.getAbsolutePath() + ":/app",
        "coderight-runner"
        );

        pb.redirectErrorStream(true);

        Process process = pb.start();

        BufferedReader reader =
                new BufferedReader(new InputStreamReader(process.getInputStream()));

        StringBuilder output = new StringBuilder();
        String line;

        while ((line = reader.readLine()) != null) {
            output.append(line);
        }

        boolean finished = process.waitFor(3, java.util.concurrent.TimeUnit.SECONDS);

        if (!finished) {
            process.destroyForcibly();
            throw new RuntimeException("Time Limit Exceeded");
        }

        return output.toString().trim();
    }
}