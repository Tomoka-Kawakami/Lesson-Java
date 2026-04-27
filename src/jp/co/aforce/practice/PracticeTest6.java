package jp.co.aforce.practice;

import java.util.ArrayList;
import java.util.Random;

public class PracticeTest6 {
	public static void main(String[] args) {
		//練習問題１
		Random random = new Random();
		int fortune = random.nextInt(4);
		String result = "";
		switch (fortune) {
		case 1:
			result = "吉です";
			break;
		case 2:
			result = "中吉です";
			break;
		case 3:
			result = "大吉です";
			break;
		default:
			result = "凶です";
			break;
		}
		System.out.println(result);

		//練習問題２
		for (int i = 1; i <= 100; i++) {
			if (i % 7 == 0) {
				System.out.print(i + ",");
			}
		}
		
		//次の問題で答えが改行されないので
		//念のためここに改行を入れています
		
		System.out.println();
		//練習問題３

		for (int y = 1; y <= 9; y++) {
			for (int x = 1; x <= 9; x++) {
				System.out.printf("%2d " , y * x);
			}
			System.out.println();
		}
		
		//練習問題４
		int num = 10; //開始となる数字
		for (int i = num; i < num + 10; i++) {
			for (int j = num; j < num + 10; j++) {
				System.out.printf("%3d ", i * j);
			}
			System.out.println();
		}
		
		// 練習問題５
		ArrayList<String> employees = new ArrayList<>();
		employees.add("斎藤");
		employees.add("田中");
		employees.add("山田");
		employees.add("鈴木");
		employees.add("高橋");
		
		ArrayList<String> submitters = new ArrayList<>();
		submitters.add("斎藤");	
		submitters.add("高橋");	
		
		System.out.println("--- 未提出者一覧 ---"); // ここはなくてもOKです。
		
		// 全社員リストを1人ずつ確認
		for (String name : employees) {
			// 提出者リストに名前が含まれていない場合
			if (!submitters.contains(name)) {
				System.out.println(name);
			}
		}
		
		// 練習問題６
		System.out.println("1~100までの素数：");
		
		for (int i = 2; i <= 100; i++) {
			boolean isPrime = true; // 素数であると仮定するフラグ
			
			// 2から「自分の数 - 1」までで割り切れるか確認
			for (int j = 2; j < i; j++) {
				if (i % j == 0) {
					isPrime = false; // 割り切れたら素数ではない
					break;           // これ以上調べる必要が無いので中断
				}
			}
			
			// フラグが true のままなら素数として出力
			if (isPrime) {
				System.out.println(i + " ");
			}
		}
		System.out.println(); // 最後に改行
	}
}
