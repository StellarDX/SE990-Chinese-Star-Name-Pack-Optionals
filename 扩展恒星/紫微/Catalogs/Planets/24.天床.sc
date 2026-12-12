// Object HD 117376  ---  High Proper Motion Star  ---  OID=@501165   (@@6768,16)  ---  coobox=1850 
// Object types: High Proper Motion Star,Near-IR Source (λ < 3 µm),Double or Multiple Star,Mid-IR Source (3 to 30 µm),Star,UV-emission Source 
// NoirLab: https://www.ctio.noirlab.edu/~atokovin/stars/stars.php?cat=HD&number=117376
Star "TIC 459223649/WISEA J132826.96+595645.2/HIP 65728/Gaia DR3 1663104284399348992/ADS 8919 C/PLX 3078/AG+60 861/BD+60 1461/CCDM J13286+5956A/FK5 500/GC 18226/GCRV 7998/GEN# +1.00117376/HD 117376/HIC 65728/HR 5085/N30 3080/PMC 90-93 356/PPM 34042/ROT 1971/SAO 16080/SKY# 24827/TD1 16873/UBV 12138/[HFE83] 953/uvby98 100117376/2MASS J13282707+5956448/PLX 3078.00/TYC 3856-621-1/WDS J13288+5956C/** S 649C/WISE J132827.00+595645.3/WEB 11635/Gaia DR2 1663104284399348992"
{
	DateUpdated     "2026-12-10"
	RA              13 28 27.0859848936
	Dec             59 56 44.832984072
	Parallax        13.8279
	AppMagn         5.4
	ParentBody      "ADS 8919"
	Class           "A1Vn"
	AbsMagn         1.1012811508498124 // -0.0025
	MassSol         2.245
	RadSol          1.9975
	LumBol          32.13639176043035 // 计算的值
	Teff            9724 // Gaia DR4
	FeH             0.043
	Age             0.31260793671239549683441218969279 // log(Age) = 8.495
}

// Object HD 117433  ---  Double or Multiple Star  ---  OID=@501166   (@@6768,17)  ---  coobox=1850 
// Object types: Near-IR Source (λ < 3 µm),Double or Multiple Star,Mid-IR Source (3 to 30 µm),Star,X-ray Source 
Barycenter "TIC 357302392/WISEA J132849.74+595541.9/HIP 65756/ADS 8919 AB/AG+60 863/BD+60 1464/CCDM J13286+5956BC/GC 18240/GSC 03856-00980/HD 117433/HIC 65756/PPM 34049/SAO 16083/2MASS J13284986+5955416/1RXS J132850.3+595535/WDS J13288+5956AB/** STF 1752/Gaia DR2 1662353524116316800/UCAC4 750-048305/WISE J132849.75+595542.0"
{
	DateUpdated     "2026-12-10"
	// Coordinate System: ICRS, Epoch: J2000, Equinox: 2000 
	RA              13 28 49.8227378067
	Dec             59 55 41.734770858
	Parallax        14.2312
    ParentBody      "ADS 8919"
	Class           "F8"

	BinaryOrbit
	{
        Period          657600
		Separation      13176.259162738295 // 182.200 asec
        PositionAngle   111
	}
}

// Object HD 117433A  ---  High Proper Motion Star  ---  OID=@8596169   (@@-1,255)  ---  coobox=1850 
// Object types: High Proper Motion Star,Double or Multiple Star,Star 
Barycenter "Gaia DR3 1662353524116316800/TYC 3856-980-1/HD 117433A/BD+60 1464A/** STF 1752A/CCDM J13286+5956B/WDS J13288+5956A"
{
	DateUpdated     "2026-12-10"
	// Coordinate System: ICRS, Epoch: J2000, Equinox: 2000 
	RA              13 28 49.8181483249
	Dec             59 55 41.687754544
	Parallax        13.6857
	AppMagn         8.13
    ParentBody      "HD 117433"

	BinaryOrbit // Tok 2020, Gr. 5
	{
		Period          500.0000
		Separation      90.25231596974929 // 13.8279"
		Eccentricity    0.600
		Inclination     117.9
		AscendingNode   165.4
		Epoch           2515608.0150642875
		ArgOfPericenter 232.9
		MeanAnomaly     0
	}
}

Star "HD 117433Aa"
{
	DateUpdated     "2026-12-10"
	ParentBody      "Gaia DR3 1662353524116316800"
	Class           "F8"
	AbsMagn         3.806335078647595 // +0.005
	MassSol         1.085
	RadSol          1.3925
	LumBol          2.5020699743143995 // 计算的值
	Teff            6152 // Gaia DR4
	FeH             -0.082
	Age             5.8884365535558896726709894107446 // log(Age) = 9.77

	BinaryOrbit // SB9_3070 2012MNRAS.422...14H
	{
		PeriodDays      120.0270
		Separation      0.6129636459621489 // 8.476 mas
		Eccentricity    0.609
		Inclination     0.0
		AscendingNode   0.0
		Epoch           2449437.648
		ArgOfPericenter 132.7
		MeanAnomaly     0
	}
}

Star "HD 117433Ab"
{
	DateUpdated     "2026-12-10"
	ParentBody      "Gaia DR3 1662353524116316800"
	Class           ""
	MassSol         0.93
}

// Object HD 117433B  ---  Spectroscopic Binary  ---  OID=@6938262   (@@-1,255)  ---  coobox=1850 
// Object types: High Proper Motion Star,Spectroscopic Binary,Double or Multiple Star,Star 
Star "Gaia DR3 1662353524115424000/SBC9 3070/TYC 3856-980-2/BD+60 1464B/** STF 1752B/CCDM J13286+5956C/HD 117433B/WDS J13288+5956B"
{
	DateUpdated     "2026-12-10"
	// Coordinate System: ICRS, Epoch: J2000, Equinox: 2000 
	RA              13 28 49.9452848741
	Dec             59 55 41.296538346
	Parallax        14.7492
	AppMagn         9.79
    ParentBody      "HD 117433"
	Class           ""
	AbsMagn         5.6238423236021475 // +0.01
	MassSol         0.97
	RadSol          1.375
	LumBol          0.8303685897539927 // 计算的值
	Teff            4699 // Gaia DR4
	FeH             -0.719
	Age             8.4139514164519509115274189380048 // log(Age) = 9.925
}