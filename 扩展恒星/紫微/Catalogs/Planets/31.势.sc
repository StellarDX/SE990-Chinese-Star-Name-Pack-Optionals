// Object HD 97855  ---  High Proper Motion Star  ---  OID=@569946   (@@4339,0)  ---  coobox=3430 
// Object types: Near-IR Source (λ < 3 µm),High Proper Motion Star,Double or Multiple Star,Star,Infra-Red Source 
Star "HD 97855 A"
{
	DateUpdated     "2026-12-10"
	ParentBody      "HD 97855"
	Class           "F6VgF6mF3"
	AbsMagn         3.5435247311694282 // +100E-6
	MassSol         1.095
	RadSol          1.425
	LumBol          3.055570319414852 // 计算的值
	Teff            6393 // Gaia DR4
	FeH             -0.276
	Age             4.7315125896148047890327111201986 // log(Age) = 9.675

	BinaryOrbit
	{
		Separation      482.3881709302361 // 12.42 asec
	}
}

// Object HD 97855B  ---  High Proper Motion Star  ---  OID=@569947   (@@4339,1)  ---  coobox=3430 
// Object types: Near-IR Source (λ < 3 µm),High Proper Motion Star,Double or Multiple Star,Star 
Star "TIC 354033189/GJ 421.1 B/GJ 9353 B/HIP 55043/Gaia DR3 842361185463337856/Pul -3 780007/LSPM J1116+5246N/ASCC 256282/USNO-B1.0 1427-00260641/ADS 8108 B/AG+53 800/CCDM J11161+5246B/CSI+53 1480 2/GC 15484/GEN# +1.00097855B/GEN# +1.20097855/GSC 03825-01303/HIC 55043/NLTT 26784/PPM 33024/SAO 27969/TYC 3825-1303-1/UBV 10259/YZ 53 3826/2MASS J11160365+5246352/WDS J11161+5246B/** STF 1520B/Gaia DR1 842361181166390272/HD 97855B/BD+53 1480B/Gaia DR2 842361185463337856"
{
	DateUpdated     "2026-12-10"
	// Coordinate System: ICRS, Epoch: J2000, Equinox: 2000 
	RA              11 16 3.6538385472
	Dec             52 46 35.315845284
	Parallax        25.743
	AppMagn         8.03 // Stellarium
	ParentBody      "HD 97855"
	Class           "G0V"
	AbsMagn         5.083195783456835 // -100E-6
	MassSol         0.9225
	RadSol          0.8775
	LumBol          0.7903919642598826 // 计算的值
	Teff            5810 // Gaia DR4
	FeH             -0.195
	Age             3.5481338923357545843321870226449 // log(Age) = 9.55
}

// Object HD 101013  ---  Spectroscopic Binary  ---  OID=@569604   (@@5015,8)  ---  coobox=3407 
// Object types: Spectroscopic Binary,High Proper Motion Star,Red Giant Branch star,Spectroscopic Binary,Near-IR Source (λ < 3 µm),Chemically Peculiar Star,Star,Infra-Red Source 
// 此恒星为天文学界首个测出完整轨道的钡星
Star "HD 101013 A"
{
	DateUpdated     "2026-12-10"
	ParentBody      "TIC 202293038"
	Class           "G9IIIb:Ba2.5"
	AbsMagn         0.02277936659356275 // -0.0925
	MassSol         2.375
	RadSol          11.3
	LumBol          64.27771673116666 // 计算的值
	Teff            4862 // Gaia DR4
	FeH             0.220
	Age             0.94406087628592338036438049660227 // log(Age) = 8.975

	BinaryOrbit // 1980MNRAS.193..957G
	{
		PeriodDays      1707
		Separation      0.93584219711758236943943347182949 // 140E9 m
		Eccentricity    0.196
		Epoch           2442240.5
		ArgOfPericenter 121
		MeanAnomaly     0
	}
}

Star "HD 101013 B"
{
	DateUpdated     "2026-12-10"
	ParentBody      "TIC 202293038"
	Class           "WD"
	MassSol         0.4 // 1
}