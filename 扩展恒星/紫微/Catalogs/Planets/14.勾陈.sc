// Object HD 20084  ---  High Proper Motion Star  ---  OID=@304605   (@@4873,1)  ---  coobox=2393 
// Object types: Red Giant Branch star,High Proper Motion Star,Double or Multiple Star,Near-IR Source (λ < 3 µm),Star,Infra-Red Source 
// NoirLab: http://www.ctio.noirlab.edu/~atokovin/stars/stars.php?cat=HD&number=20084
Barycenter "HD 20084 A"
{
	ParentBody      "HD 20084"
	BinaryOrbit
	{
		Separation      22.523291130600096 // 0.198 asec
	}
}

Star "HD 20084 Aa"
{
	DateUpdated     "2026-12-06"
	ParentBody      "HD 20084 A"
	Class           "G5IIFe-1CH2Ba1:"
	AbsMagn         0.2303666990462918 // -0.0988
	MassSol         2.375
	RadSol          10.85
	LumBol          69.62925942369756 // 计算的值
	Teff            5062 // Gaia DR4
	FeH             -0.077
	Age             0.77624711662869173389370097799424 // log(Age) = 8.89

	BinaryOrbit // 1989Obs...109..180G
	{
		PeriodDays      1088.3000
		Separation      3.3100137642334655 // 29.098 mas
		Eccentricity    0.060
		Inclination     0.0
		AscendingNode   0.0
		Epoch           2447184
		ArgOfPericenter 285.0
		MeanAnomaly     0
	}
}

Star "HD 20084 Ab"
{
	ParentBody      "HD 20084 A"
	Class           "WD?" // 主星是钡星，伴星大概率为白矮星
	MassSol         0.64
}

Star "HD 20084 B"
{
	ParentBody      "HD 20084"
	Class           "F0V"
}