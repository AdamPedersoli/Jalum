package src.metier;

public enum Relation
{
		HERITAGE('H'),
		IMPLEMENTATION('I'),
		ASSOCIATION('A');

	private final char relation;

	private Relation(char relation)
	{
		this.relation = relation;
	}


	public char getRelation()
	{
		return this.relation;
	}
}
