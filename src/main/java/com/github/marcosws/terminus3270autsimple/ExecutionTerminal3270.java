package com.github.marcosws.terminus3270autsimple;

import java.io.IOException;

import com.github.marcosws.terminus3270autsimple.routes.CheckBalance;
import com.github.marcosws.terminus3270autsimple.routes.RepeatedFields;

public class ExecutionTerminal3270 {

	public static void main(String[] args) throws IOException {
		
		CheckBalance checkBalance = new CheckBalance();
		checkBalance.checkBalanceExecution();
		
		RepeatedFields RepeatedFields = new RepeatedFields();
		RepeatedFields.repeatedFieldsExecution();
		
	}

}
