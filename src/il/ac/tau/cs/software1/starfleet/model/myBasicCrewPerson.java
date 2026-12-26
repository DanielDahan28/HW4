package il.ac.tau.cs.software1.starfleet.model;

public abstract class myBasicCrewPerson implements CrewMember {
    private int age;
	private int yearsInService;
	private String name;

    public myBasicCrewPerson(int age, int yearsInService, String name){
		// TODO (Question 1): implement
		this.age = age;
		this.yearsInService = yearsInService;
		this.name = name;
	}

	@Override
	public String getName() {
		// TODO (Question 1): implement
		return name;
	}

	@Override
	public int getAge() {
		// TODO (Question 1): implement
		return age;
	}

	@Override
	public int getYearsInService() {
		// TODO (Question 1): implement
		return yearsInService;
	}

    @Override
    public boolean equals(Object person)
    {
        if(person instanceof myBasicCrewPerson)
            return this.name.equals(((myBasicCrewPerson)person).getName());
        return false;
    }

    @Override
    public int hashCode()
    {
        return name.hashCode();
    }
}
