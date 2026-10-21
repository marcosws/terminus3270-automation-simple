package com.github.marcosws.terminus3270autsimple.routes;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import com.github.marcosws.terminus3270.S3270Emulator;
import com.github.marcosws.terminus3270.S3270Session;
import com.github.marcosws.terminus3270.enums.EmulatorMode;
import com.github.marcosws.terminus3270.enums.PFKey;
import com.github.marcosws.terminus3270autsimple.utils.ConfigFakeS3270;


public class CheckBalance {
	
	public void checkBalanceExecution() throws IOException {
		
		/* 
		 * Config use Fakes3270 for this examples
		 * 
		 * 		ConfigFakeS3270.configSetup();
		 * 		String path = System.getProperty("s3270.path");
		 * 
		 * Real Examples:
		 * 
		 * 		S3270Session session = new S3270Session();
		 *		S3270Emulator emulator = new S3270Emulator(session); // Headless default mode;
		 *
		 *		emulator.getSession().connect("192.168.0.1", "23");
		 *=========================================================================================
		 *		S3270Session session = new S3270Session(List.of("ws3270"), Map.of());
		 *		S3270Emulator emulator = new S3270Emulator(session); // Headless default mode;
		 *
		 *		emulator.getSession().connect("192.168.0.1", "23");
		 *==========================================================================================
		 *		import java.util.List;
		 *		import java.util.Map;
		 *		
		 *		// ... dentro do seu método setUp()
		 *		String path = System.getProperty("s3270.path");
		 *		
		 *		session = new S3270Session(
		 *		    List.of(
		 *		        path,           // O caminho do binário (fake ou real)
		 *		        "-model", "2",  // Parâmetro de modelo
		 *		        "-utf8",        // Parâmetro de utf8
		 *		        "meu-mainframe.empresa.com.br", // Host
		 *		        "23"            // Porta
		 *		    ),
		 *		    Map.of() // Sem variáveis de ambiente adicionais necessárias
		 *		);
		 *		
		 *		session = new S3270Session(
		 *		    List.of(path),
		 *		    Map.of(
		 *		        "FAKES3270_SCENARIO", "caminho/para/cenario.txt",
		 *		        "FAKES3270_LOG", "/tmp/s3270_log.txt"
		 *		    )
		 *		);
		 *============================================================================================
		 *
		 *     
		*/
		ConfigFakeS3270.configSetup();
		String path = System.getProperty("s3270.path");
		
		S3270Session session = new S3270Session(List.of(path), Map.of());
		S3270Emulator emulator = new S3270Emulator(session, EmulatorMode.VIEWER_MODE); // Execution with Terminal Viewer
		//S3270Emulator emulator = new S3270Emulator(session, EmulatorMode.HEADLESS_MODE); // Execution with Headless Mode
		
		emulator.getSession().connect("fake", "23"); // connect:  Host, Port
		
		System.out.println(emulator.asciiScreen());
		emulator.pauseScript(); // pause script - continue execution with Terminal Viewer (Continue Button)
		
		emulator.sendTextByField("Userid:", "TESTE"); // send text by field indentifier emulator.sendTextByField({field}, {text});
		
		emulator.tab(); // send key Tab
		
		emulator.sendTextByField("Password:", "1234");
		
		System.out.println(emulator.asciiScreen());
		emulator.pauseScript();
		
		emulator.enter(); // send key Enter
		
		System.out.println(emulator.asciiScreen());
		emulator.pauseScript();
		
		String option = emulator.getTextBeforeField("- SALDO", 3);
		emulator.sendTextByField("Opcao ==>", option.trim());
		
		System.out.println(emulator.asciiScreen());
		emulator.pauseScript();
		
		emulator.enter();
		
		System.out.println("Conta: " + emulator.getTextByField("Conta:", 20));
		System.out.println("Titular: " + emulator.getTextByField("Titular:", 20));
		System.out.println("Saldo atual: " + emulator.getTextByField("Saldo atual:", 20));
		System.out.println("Limite: " + emulator.getTextByField("Limite:", 20));
		System.out.println("Status: " + emulator.getTextByField("Status:", 20));
		
		System.out.println(emulator.asciiScreen());
		emulator.pauseScript();
		
		emulator.pressPF(PFKey.PF3); // send key F3
		
		System.out.println(emulator.asciiScreen());
		emulator.pauseScript();
		
		emulator.pressPF(PFKey.PF3);
		
		System.out.println(emulator.asciiScreen());
		emulator.pauseScript();
		
		emulator.getSession().disconnect(); // Disconnect session
		emulator.getSession().quit(); // exit session

	}
	
}
