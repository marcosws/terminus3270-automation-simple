package com.github.marcosws.terminus3270autsimple.routes;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import io.github.marcosws.terminus3270.S3270Emulator;
import io.github.marcosws.terminus3270.S3270Session;
import io.github.marcosws.terminus3270.enums.EmulatorMode;
import com.github.marcosws.terminus3270autsimple.utils.ConfigFakeS3270;

public class RepeatedFields {
	
	public void repeatedFieldsExecution() throws IOException {
		
		
		ConfigFakeS3270.configSetup();
		String path = System.getProperty("s3270.path");
		
		S3270Session session = new S3270Session(List.of(path), Map.of());
		S3270Emulator emulator = new S3270Emulator(session, EmulatorMode.VIEWER_MODE); 

		emulator.getSession().connect("fake", "23");
		
		System.out.println(emulator.asciiScreen());
		emulator.pauseScript(); // pause script - continue execution with Terminal Viewer (Continue Button)
		
		emulator.sendTextByLabel("Userid:", "TESTE"); // send text by field indentifier emulator.sendTextByField({field}, {text});
		emulator.tab(); // send key Tab
		emulator.sendTextByLabel("Password:", "1234");
		System.out.println(emulator.asciiScreen());
		emulator.pauseScript();
		emulator.enter(); // send key Enter
		
		System.out.println(emulator.asciiScreen());
		emulator.pauseScript();
		
		String option = emulator.getTextBeforeField("- CAMPOS COM NOMES REPETIDOS", 3);
		emulator.sendTextByLabel("Opcao ==>", option.trim());
		
		System.out.println(emulator.asciiScreen());
		emulator.pauseScript();
		
		emulator.enter();
		
		/*
		 *   Row: 4  Nome:
		 *           |   |
		 *   Col:   11  16 
		 *           |   +--- Get Position After Field - [14:53:57] Get Position After Field | field='Nome:'; position='row=4, col=16'
		 *           +------- Get Text By Position     - [14:51:48] Get Text By Position | row=4; col=11; size=5; result='Nome:'
		 *               
		 * 
		 *  [14:51:48] Get Text By Position | row=4; col=11; size=5
		 *	[14:51:48] Get Text By Position | row=4; col=11; size=5; result='Nome:'
		 *	[14:51:57] Get Text By Position | row=6; col=11; size=5
		 *	[14:51:57] Get Text By Position | row=6; col=11; size=5; result='Nome:'
		 *	[14:52:04] Get Text By Position | row=8; col=11; size=5
		 *	[14:52:04] Get Text By Position | row=8; col=11; size=5; result='Nome:'
		 *	[14:53:57] Get Position After Field | field='Nome:'
		 *	[14:53:57] Get Position After Field | field='Nome:'; position='row=4, col=16'
		 * */
		
		emulator.pauseScript();

		emulator.moveAndSendString(4, 16, "Ana");
		System.out.println("[" + emulator.getText(4, 11, 9) + "]");
		emulator.moveAndSendString(6, 16, "Bia");
		System.out.println("[" + emulator.getText(6, 11, 9) + "]");
		emulator.moveAndSendString(8, 16, "Judith");
		System.out.println("[" + emulator.getText(8, 11, 12) + "]");
		emulator.pauseScript();
		
		emulator.enter();
		
		
		emulator.getSession().disconnect(); // Disconnect session
		emulator.getSession().quit(); // exit session

		

		
		
		
		
	}

}
