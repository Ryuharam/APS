import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

public class Main {

	static List<Integer> restPlace;

	public static void main(String[] args) throws Exception {

		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		String c = br.readLine();

		switch (c) {
		case "M":
			System.out.println("MatKor");
			break;
		case "W":
			System.out.println("WiCys");
			break;
		case "C":
			System.out.println("CyKor");
			break;
		case "A":
			System.out.println("AlKor");
			break;
		case "$":
			System.out.println("$clear");
			break;
		}

	} // main

} // Main class