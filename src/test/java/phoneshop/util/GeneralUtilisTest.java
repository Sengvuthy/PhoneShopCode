package phoneshop.util;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class GeneralUtilisTest {
	
//	@Test
//	public void testGetEvenNumber() {
//		//Given
//		List<Integer> list = List.of(4,5,3,20,6,8);
//		//When
//		List<Integer> evenNumber = GeneralUtils.getEvenNumber(list);
//		//Then
//		assertEquals(4, evenNumber.size());
//		assertEquals(4, evenNumber.get(0));
//	}
//
//	@Test
//	public void testToIntegerList() {
//		//Given
//		List<String> names = List.of("Dara", "Cheata", "Thida");
//		//When
//		List<Integer> list = GeneralUtils.toIntegerList(names);
//		//Then
//		assertEquals(3, list.size());
//		assertEquals(4, list.get(0));
//		assertEquals(6, list.get(1));
//		assertEquals(5, list.get(2));
//	}
	
	@Test
	public void showPassword() {
		BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
		String encode = passwordEncoder.encode("dara123");
		System.out.println(encode);
	}
}
