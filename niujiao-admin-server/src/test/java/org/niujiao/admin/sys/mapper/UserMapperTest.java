package org.niujiao.admin.sys.mapper;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.module.SimpleModule;
import lombok.SneakyThrows;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.niujiao.admin.sys.domain.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

/**
 * @author niujiao
 * @date 2024/8/2 21:59
 */
@SpringBootTest
public class UserMapperTest {

	private final static ObjectMapper objectMapper = new ObjectMapper();

	@BeforeAll
	public static void configureObjectMapper() {

		SimpleModule module = new SimpleModule();
		module.addSerializer(Date.class, new JsonSerializer<Date>() {

			private final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

			@Override
			public void serialize(Date value, JsonGenerator gen, SerializerProvider provider) throws IOException {
				String formattedDate = sdf.format(value);
				gen.writeString(formattedDate);
			}
		});

		module.addDeserializer(Date.class, new JsonDeserializer<Date>() {

			private final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			private final TimeZone timeZone = TimeZone.getTimeZone("UTC");
			@SneakyThrows
			@Override
			public Date deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
				sdf.setTimeZone(timeZone);
				String dateAsString = p.getText();
				return sdf.parse(dateAsString);
			}
		});

		objectMapper.registerModule(module);
	}

	@Autowired
	private UserMapper userMapper;

	@Test
	public void insert() throws IOException {
		ClassPathResource classPathResource = new ClassPathResource("mockdata/mapper/user_insert.json");
		try (InputStream inputStream = classPathResource.getInputStream()) {
			User user = objectMapper.readValue(inputStream, User.class);
			int ret = userMapper.insert(user);
			Assertions.assertTrue(ret > 0);
		}
	}
}