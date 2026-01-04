package org.omrbranch;
import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Emplo {
	private int page;
	private int per_page;
	private int total;
	private int total_pages;
	private ArrayList<Emplo2> data;
	private Emplo1 support;

}
