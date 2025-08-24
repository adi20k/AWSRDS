package com.projects.aditya.config;
 import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.zaxxer.hikari.HikariDataSource;

import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.secretsmanager.SecretsManagerClient;
import software.amazon.awssdk.services.secretsmanager.model.GetSecretValueRequest;
import software.amazon.awssdk.services.secretsmanager.model.GetSecretValueResponse;	

@Configuration
public class MyDBConfig {
	private static Environment env;
	
	public MyDBConfig(Environment env) {
        this.env = env;
    }


	@Bean
	public DataSource dataSource() throws JsonMappingException, JsonProcessingException {
		String secret = getSecret();

		JsonNode secretNode = new ObjectMapper().readTree(secret);

		String username = secretNode.get("engine").asText();
		String pwd = secretNode.get("password").asText();
		String host = secretNode.get("host").asText();
		String port = secretNode.get("port").asText();

String dbName = secretNode.has("dbname") ? secretNode.get("dbname").asText() : "";
System.out.println("Connecting with username: " + username);
System.out.println("Host: " + host);
System.out.println("pwd: " + pwd);
System.out.println("DB: " + dbName);
		HikariDataSource dataSource = new HikariDataSource();
		dataSource.setJdbcUrl("jdbc:postgresql://" + host + ":" + port + "/" );
		dataSource.setUsername(username);
		dataSource.setPassword(pwd);
		return dataSource;

	}

	public static String getSecret() {
		SecretsManagerClient client;
		String secretName = "myDB-secret";
		Region region = Region.of("ap-south-1");
		AwsBasicCredentials creds = AwsBasicCredentials.create(env.getProperty("aws.accessKeyId"),
				env.getProperty("aws.secretAccessKey"));
		// Create a Secrets Manager client
		client = SecretsManagerClient.builder().credentialsProvider(StaticCredentialsProvider.create(creds))
				.region(region).build();
		GetSecretValueRequest getSecretValueRequest = GetSecretValueRequest.builder().secretId(secretName).build();

		GetSecretValueResponse getSecretValueResponse;

		try {
			getSecretValueResponse = client.getSecretValue(getSecretValueRequest);
		} catch (Exception e) {
			// For a list of exceptions thrown, see
			// https://docs.aws.amazon.com/secretsmanager/latest/apireference/API_GetSecretValue.html
			throw e;
		}

		return getSecretValueResponse.secretString();

		// Your code goes here.
	}
}
