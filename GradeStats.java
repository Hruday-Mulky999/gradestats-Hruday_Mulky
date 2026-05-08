/* Hruday Mulky
 * Period 7
 * 1/20/26
 * GradeStats.java
 * Program description:
 * This program Takes in the grades of the students and makes a report, telling
 * who score less than 75%, minimum and maximum score,average and median score
 * Working on: Nested for loops, arrays
 * Pseudocode:
 * import Scanner
 * class header
 * 	D&I private ina array scores and int noInputted
 * 	constructor
 * 		Initialize score to length of 20 and noInputted to 0
 * 	main
 * 		Create instance of class called run
 * 		use run to call runIt()
 * 	runIt()
 * 		print 3 BLs
 * 		D&I String allUnder75,int finalMaximum, int finalMinimum, double finalAverage, double finalMedian
 * 		call getAllScores()
 * 		call printAllScores() 
 * 		set allUnder75 as scoresUnder75()
 * 		set finalMaximum as getMaximum()
 * 		set finalMinimum as getMinimum()
 * 		set finalAverage as getAverage()
 * 		call sortScores()
 * 		set finalMedian as getMedian()
 * 		call printAll, sending in allUnder75,finalMaximum, finalMinimum, finalAverage, finalMedian
 * 		print 3 BLs
 * 	getAllScores()
 * 		D&I scanner read, int scoreNo as 0, int array extraArray with length of 10
 * 		STring currentScore as empty and int noNumbers as 0
 * 		create a do-while loop
 * 			setnoNumbers as 0
 * 			Ask the user for the score or type quit to stop
 * 			set currentScore as read.next()
 * 			create a for loop where int i starts at 0, i increments each time and
 * 			runs while i is lesser than length of currentScore
 * 				D&I char character as the char at index i of currentScore
 * 				if the int value of character is between 49 and 59 or is 43 or 45
 * 					increment noNumbers by 1
 * 			if the length of scores is equal to scoreNo and noNumbers is equal to currentScore's length
 * 				save extraArray as new length of length of scores
 * 				create a for loop where int i=0,runs when i<scores.length and increments each time
 * 					save extraArray at index i as scores at index i
 * 				save scores with a new length of scores.length*2
 * 				create a for loop where int i=0,runs when i<extraArray.length and increments each time
 * 					save scores at index i as extraArray at index i
 * 			if currentScore is not "quit" ignoring case and noNumbers is the length of currentScore
 * 				save scores at index of scoreNo as parseInt of currentScore
 * 				increment scoreNo
 * 				increment noInputted
 * 			else if noNumbers is not the length of currentScore and currentScore is not "quit" ignoring case
 * 				tell user that the input is not valid for the program
 * 		the condition of the do while loop is currentScore is not "quit" ignoring case
 * 	printAllScores
 * 		print out the header of the list of scores
 * 		create a for loop where int i=0, runs when i<noInputted and increment i each time
 * 			print the sudent no as i+1 and the value of scores at index i
 * 	scoresUnder75
 *      D&I int no75 as 0
 * 		D&I int noPrint as 0
 * 		D&I string studentsUnder75
 *      create a for loop where int i=0, runs when i<noInputted and increment i each time
 *          if scores at index i is lesser than or equal to 75
 *              increment no75
 * 		if no75 is 1
 * 			add the header of who got less than 75, using no75 to tell no of students who got the score, which is 1 student to studentsUnder75
 * 		else
 * 			add the header of who got less than 75, using no75 to tell no of students who got the score to studentsUnder75
 * 		create a for loop where int i=0, runs when i<noInputted and increment i each time
 * 			if scores at index i is lesser than or equal to 75
 * 				add the student no as i+1to studentsUnder75
 * 				increment noPrinted
 * 				if noPrinted is not no75
 * 					add a comma and a space to studentsUnder75
 * 				else
 * 					add a fullstop to studentsUnder75
 * 	getMaximum
 * 		D&I int maximum as value of score a index 0
 * 		create a for loop where int i=1, runs when i<noInputted and increment i each time
 * 			set maximum as Math.max of values maximum and scores[i]
 *      return maximum
 * 	getMinimum
 * 		D&I int mainimum as value of score a index 0
 * 		create a for loop where int i=1, runs when i<noInputted and increment i each time
 * 			if scores[i] is lesser than maximum
 * 				save minimum as scores[i]
 *      return minimum
 * 	getAverage
 * 		D&I int totalScore as 0
 * 		create a for loop where int i=0, runs when i<noInputted and increment i each time
 * 			increment totalScore with scores at index of i
 * 		return (double)((totalScore))/(noInputted)-the average score 
 * 	sortScores
 * 		create a for loop where int i=1, runs when i<noInputted and increment i each time
 * 			create a for loop where int loop=i, runs when loop>0 and derement loop each time
 * 				if scores at loop index<scores at loop-1 index
 * 					D&I int temp as scores at loop index 
 * 					set scores at loop index as scores at loop-1 index
 * 					set scores at index loop-1 as temp
 * 	getMedian
 * 		if noInputted is odd
 * 			return the value of score at index of noInputted/2 
 * 		else
 * 			return the average of the values at indices of noInputted/2 and noInputted/2-1
 * 	printAll(String under75Sentence, int printMaximum, int printMinimum, double printAverage, double printMedian)
 * 		print out the under75Sentence, noInputted, printMaximum, printMinimum, printAvreage, printMedian using printf
 */
import java.util.Scanner;//import scanner
public class GradeStats//class header
{
    private int[] scores;//D&I FV int array scores
	private int noInputted;//D&I FV int noInputted
	public GradeStats()//constructor
	{
		scores = new int[20];//Initialize scores with length 20
		noInputted=0;//initialize noInputted
	}
	public static void main(String[] args)//main()
	{
		GradeStats run = new GradeStats();//create instance of class called run
		run.runIt();//use run to call runIt
	}
	public void runIt()//runIt()
	{
	    System.out.println("\n\n\n");//print 3 BLs
	    System.out.println("Welcome to GradeStats.java. This program will take in all the grades and find out\nwho score less than 75%,"+
	    " minimum and maximum score,average and median score\n");//tell user what the program does
		int finalMaximum=-1;//D&I String allUnder75,int finalMaximum, int finalMinimum, double finalAverage, double finalMedian
		int finalMinimum=-1;
		double finalAverage=-1.0;
		double finalMedian=-1.0;
		String allUnder75="";
		getAllScores();//call getAllScores()
		printAllScores();//call printAllScores() 
		allUnder75=scoresUnder75();//set allUnder75 as scoresUnder75()
		finalMaximum=getMaximum();//set finalMaximum as getMaximum()
		finalMinimum=getMinimum();//set finalMinimum as getMinimum()
		finalAverage=getAverage();//set finalAverage as getAverage()
		sortScores();//call sortScores()
		finalMedian=getMedian();//set finalMedian as getMedian()
		printAll(allUnder75,finalMaximum, finalMinimum, finalAverage, finalMedian);//call printAll, sending in allUnder75,finalMaximum, finalMinimum, finalAverage, finalMedian
		System.out.println("\n\n\n");//print 3 BLs
	}
	public void getAllScores()//getAllScores()
	{
		Scanner read = new Scanner(System.in);//D&I scanner read
		int scoreNo=0;//D&I int scoreNo as 0
		int[] extraArray=new int[10];//D&I int array extraArray with length 10
		String currentScore="";//D&I string currentScore as empty
		int noNumbers=0;//D&I int noNumbers as 0
		do
		{
			noNumbers=0;//set noNumbers as 0
			System.out.print("Type in the score(must be an integer value,preferably which makes sense for a grade(0 to 100)). Type \"Quit\" to end the program --> ");
			//ask user for score
			currentScore= read.next();//read user's input and save it to currentScore
			for(int i=0;i<currentScore.length();i++)//for loop where int i=0, runs when i<length of currentScore and increment i each time
			{
				char character=currentScore.charAt(i);//D&I char character as the char at index i of currentScore
				if(((int)(character)>47)&&((int)(character)<58)||(int)(character)==43||(int)(character)==45)//if the int value of character is between 49 and 59
				//or is 43 or 45
				{
					noNumbers++;//increment noNumbers by 1
				}
			}
			if(scores.length==scoreNo&&noNumbers==currentScore.length())//if the length of scores is equal to scoreNo and noNumbers is equal to currentScore's length
			{
				extraArray=new int[scores.length];//save extraArray as new length of length of scores
				for(int i=0;i<scores.length;i++)//for loop where int i=0,runs when i<scores.length and increments each time
				{
					extraArray[i]=scores[i];//save extraArray at index i as scores at index i
				}
				scores= new int[scores.length*2];//save scores with a new length of scores.length*2
				for(int i=0;i<extraArray.length;i++)//for loop where int i=0,runs when i<extraArray.length and increments each time
				{
					scores[i]=extraArray[i];//save scores at index i as extraArray at index i
				}
			}
			if(!currentScore.equalsIgnoreCase("quit")&&noNumbers==currentScore.length())//if currentScore is not "quit" ignoring case 
			//and noNumbers is the length of currentScore
			{
				scores[scoreNo]=Integer.parseInt(currentScore);//save scores at index of scoreNo as parseInt of currentScore
				scoreNo++;//increment scoreNo
				noInputted++;//increment noInputted
			}
			else if(noNumbers!=currentScore.length()&&!currentScore.equalsIgnoreCase("quit"))//else if noNumbers is not the length of currentScore 
			//and currentScore is not "quit" ignoring case
			{
				System.out.println("The input is not valid for this program. Try again");//tell user that the input is not valid for the program
			}
		}while(!currentScore.equalsIgnoreCase("quit"));//the condition of the do while loop is currentScore is not "quit" ignoring case
	}
	public void printAllScores()//printAllScores()
	{
		System.out.println("\nHere are all the scores(data) which has been entered:");//print out the header of the list of scores
		for(int i=0;i<noInputted;i++)//create a for loop where int i=0, runs when i<noInputted and increment i each time
		{
			System.out.println("Student "+(i+1)+"'s score: "+scores[i]);//print the sudent no as i+1 and the value of scores at index i
		}
	}
	public String scoresUnder75()//scoresUnder75()
	{
	    int no75=0;//D&I int no75 as 0
		int noPrinted=0;//D&I int noPrinted as 0
		String studentsUnder75="";//D&I string studentsUnder75 as empty
	    for(int i=0;i<noInputted;i++)//create a for loop where int i=0, runs when i<noInputted and increment i each time
		{
		    if(scores[i]<=75)//if scores at index i is lesser than or equal to 75
		    {
		        no75++;//increment no75
            }
        }
		if(no75==1)//if no75 is 1
			studentsUnder75+="\nThere was "+no75+" students who got less than 75%: ";//add the header of who got less than 75, 
		//using no75 to tell no of students who got the score(which is 1) to studentsUnder75
		else//else
			studentsUnder75+="\nThere were "+no75+" students who got less than 75%: ";//add the header of who got less than 75, 
		//using no75 to tell no of students who got the score to studentsUnder75
		for(int i=0;i<noInputted;i++)//create a for loop where int i=0, runs when i<noInputted and increment i each time
		{
		    if(scores[i]<=75)//if scores at index i is lesser than or equal to 75
		    {
		       studentsUnder75+="Student "+(i+1);//add the student no as i+1 to studentsUnder75
				noPrinted++;//increment noPrinted
				if(noPrinted!=no75)//if noPrinted is not equal to no75
					studentsUnder75+=", ";//add a comma and a space to studentsUnder75
				else//else
        			studentsUnder75+=".";//add a fullstop to studentsUnder75
            }
        }
		return studentsUnder75;//return studentsUnder75
	}
	public int getMaximum()//getMaximum()
	{
		int maximum=scores[0];//D&I int maximum as value of score a index 0
		for(int i=1; i<noInputted;i++)//create a for loop where int i=1, runs when i<noInputted and increment i each time
		{
			maximum=Math.max(maximum,scores[i]);//set maximum as Math.max of values maximum and scores[i]
		}
		return maximum;//return maximum
	}
	public int getMinimum()//getMinimum()
	{
		int minimum=scores[0];//D&I int mainimum as value of score a index 0
		for(int i=1; i<noInputted;i++)//create a for loop where int i=1, runs when i<noInputted and increment i each time
		{
		    if(scores[i]<minimum)//if scores[i] is lesser than maximum
		    {
				minimum=scores[i];//save minimum as scores[i]
		    }
		}
		return minimum;//return minimum
	}
	public double getAverage()//getAverage()
	{
		int totalScore=0;//D&I int totalScore as 0
		for(int i=0;i<noInputted;i++)//create a for loop where int i=0, runs when i<noInputted and increment i each time
		{
		    totalScore+=scores[i];//increment totalScore with scores at index of i
        }
		return (double)(totalScore)/(noInputted);//return (double)(total)/(noInputted)-average score
	}
	public void sortScores()//sortScores()
	{
		for(int i=1; i<noInputted; i++)//create a for loop where int i=1, runs when i<noInputted and increment i each time
		{
			for(int loop=i;loop>0;loop--)//create a for loop where int loop=i, runs when loop>0 and derement loop each time
			{
				if(scores[loop]<scores[loop-1])//if scores at loop index<scores at loop-1 index
				{
					int temp=scores[loop];//D&I int temp as scores at loop index 
					scores[loop]=scores[loop-1];//set scores at loop index as scores at loop-1 index
					scores[loop-1]=temp;//set scores at index loop-1 as temp
				}
			}
		}
	}
	public double getMedian()//getMedian()
	{
		if(noInputted%2==1||noInputted==0)//if noInputted is odd
		{
        		return (double)(scores[noInputted/2]);//return the value of score at index of noInputted/2
        }
        else//else
        {
				return ((scores[noInputted/2])+(scores[noInputted/2-1]))/2.0;
				//return the average of the values at indices of noInputted/2 and noInputted/2-1
        }
	}
	public void printAll(String under75Sentence,int printMaximum, int printMinimum, double printAverage, double printMedian)
	{
		System.out.print(under75Sentence);//print under75Sentence
		System.out.printf("\n\n%-23s%-4d","Number of scores: ",noInputted);//Print out the no of scores using noInputted and printf
		System.out.printf("\n%-23s%-4d","Maximum: ",printMaximum);//print printMaximum using printf
		System.out.printf("\n%-23s%-4d","Minimum: ",printMinimum);//print printMinimum using printf
		System.out.printf("\n%-23s%-6.1f","Average score: ",printAverage);//print printAverage using printf
		System.out.printf("\n%-23s%-6.1f","Median score: ",printMedian);//print out the printMedian using printf
	}
}
