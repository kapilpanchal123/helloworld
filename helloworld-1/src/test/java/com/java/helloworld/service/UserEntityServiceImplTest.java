package com.java.helloworld.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.java.helloworld.dto.UserDTO;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
class UserEntityServiceImplTest {
	private static final int RUNS = 1_000_000;
	
	@Autowired
	private ObjectMapper objectMapper;

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
	}

	@Disabled
	@Test
	void testAddUser() throws JsonProcessingException {
//		ObjectMapper mapper = new ObjectMapper();
		
		UserDTO dto = new UserDTO();
		dto.setUsername("username1");
		dto.setEmail("email1@email.com");
		dto.setFirstname("");
		dto.setAge(10);
		
		String json = objectMapper.writeValueAsString(dto);
		log.info("Json Payload, {}", json);
		
		// Default ObjectMapper (includes nulls/empties)
    ObjectMapper defaultMapper = new ObjectMapper();

    // Optimized ObjectMapper (exclude null/empty)
    ObjectMapper optimizedMapper = new ObjectMapper();
    optimizedMapper.setSerializationInclusion(JsonInclude.Include.NON_EMPTY);

    // One-time serialization
    String jsonDefault = defaultMapper.writeValueAsString(dto);
    String jsonOptimized = optimizedMapper.writeValueAsString(dto);

    System.out.println("Default JSON:   " + jsonDefault);
    System.out.println("Optimized JSON:" + jsonOptimized);
    System.out.println("Default Size:   " + jsonDefault.getBytes().length + " bytes");
    System.out.println("Optimized Size:" + jsonOptimized.getBytes().length + " bytes");

    // Performance benchmark (serialize 1 million times)
    int iterations = 1_000_000;

    long startDefault = System.currentTimeMillis();
    for (int i = 0; i < iterations; i++) {
        defaultMapper.writeValueAsString(dto);
    }
    long endDefault = System.currentTimeMillis();

    long startOptimized = System.currentTimeMillis();
    for (int i = 0; i < iterations; i++) {
        optimizedMapper.writeValueAsString(dto);
    }
    long endOptimized = System.currentTimeMillis();

    System.out.println("\nSerialization time for " + iterations + " runs:");
    System.out.println("Default:   " + (endDefault - startDefault) + " ms");
    System.out.println("Optimized: " + (endOptimized - startOptimized) + " ms");
    System.out.println("=======");
	
    // Warm up JVM
    for (int i = 0; i < 10_000; i++) {
        defaultMapper.writeValueAsString(dto);
        optimizedMapper.writeValueAsString(dto);
    }

    // ---- Memory benchmark ----
    long beforeUsedMem = usedMemory();
    long totalBytesDefault = 0;
    for (int i = 0; i < RUNS; i++) {
        String json1 = defaultMapper.writeValueAsString(dto);
        totalBytesDefault += json1.getBytes().length;
    }
    long afterUsedMem = usedMemory();
    long memDefault = afterUsedMem - beforeUsedMem;

    long beforeUsedMem2 = usedMemory();
    long totalBytesOptimized = 0;
    for (int i = 0; i < RUNS; i++) {
        String json2 = optimizedMapper.writeValueAsString(dto);
        totalBytesOptimized += json2.getBytes().length;
    }
    long afterUsedMem2 = usedMemory();
    long memOptimized = afterUsedMem2 - beforeUsedMem2;

    // Print results
    System.out.println("Serialized size (1 object):");
    System.out.println("Default:   " + defaultMapper.writeValueAsString(dto).getBytes().length + " bytes");
    System.out.println("Optimized: " + optimizedMapper.writeValueAsString(dto).getBytes().length + " bytes");

    System.out.println("\nTotal payload size across " + RUNS + " runs:");
    System.out.println("Default:   " + humanReadable(totalBytesDefault));
    System.out.println("Optimized: " + humanReadable(totalBytesOptimized));

    System.out.println("\nApprox. additional heap usage during benchmark:");
    System.out.println("Default:   " + humanReadable(memDefault));
    System.out.println("Optimized: " + humanReadable(memOptimized));
	}
	
	@Test
	void testAddUserListOptimizationJsonPayload() throws JsonProcessingException {
	// Default mapper (serializes nulls)
    ObjectMapper defaultMapper = new ObjectMapper();

    // Optimized mapper (ignores null/empty)
    ObjectMapper optimizedMapper = new ObjectMapper();
    optimizedMapper.setSerializationInclusion(JsonInclude.Include.NON_EMPTY);

    // Generate 10k users with many nulls
    List<UserDTO> users = new ArrayList<>();
    for (int i = 0; i < 10_000; i++) {
        users.add(UserDTO.builder()
                .username("user" + i)
                .email("email" + i + "@test.com")
                .age(20 + (i % 10))
                .build());
    }

    // Serialize once
    String defaultJson = defaultMapper.writeValueAsString(users);
    String optimizedJson = optimizedMapper.writeValueAsString(users);

    System.out.println("Default Size:   " + defaultJson.length() / 1024 + " KB");
    System.out.println("Optimized Size:" + optimizedJson.length() / 1024 + " KB");

    // Benchmark serialization time
    long t1 = System.currentTimeMillis();
    for (int i = 0; i < 100; i++) {
        defaultMapper.writeValueAsString(users);
    }
    long t2 = System.currentTimeMillis();
    for (int i = 0; i < 100; i++) {
        optimizedMapper.writeValueAsString(users);
    }
    long t3 = System.currentTimeMillis();

    System.out.println("\nSerialization time for 100 runs of 10k users:");
    System.out.println("Default:   " + (t2 - t1) + " ms");
    System.out.println("Optimized: " + (t3 - t2) + " ms");
	}
	
	private static long usedMemory() {
    Runtime.getRuntime().gc();
    return Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
	}

	private static String humanReadable(long bytes) {
	    if (bytes < 1024) return bytes + " B";
	    int exp = (int) (Math.log(bytes) / Math.log(1024));
	    return String.format("%.1f %sB",
	            bytes / Math.pow(1024, exp),
	            "KMGTPE".charAt(exp - 1));
	}
}
