/**
 * data.js
 * Verified sample dataset for the Legal Aid & Rights Awareness Portal (India).
 * Structured cleanly so a Java Spring Boot + MySQL backend can replace these
 * local arrays with REST API responses via js/api.js without changing UI code.
 */
(function () {
  'use strict';

  window.LegalAidPortal = window.LegalAidPortal || {};

  var categories = [
    {
      id: 'fundamental-rights',
      name: 'Fundamental Rights',
      icon: 'shield',
      shortDesc: 'Constitutional protections guaranteed to citizens and persons under Part III of the Constitution of India.',
      articleRange: 'Articles 14 – 32'
    },
    {
      id: 'consumer-rights',
      name: 'Consumer Rights',
      icon: 'shopping-bag',
      shortDesc: 'Protections against defective goods, deficient services, unfair trade practices, and e-commerce disputes.',
      articleRange: 'Consumer Protection Act, 2019'
    },
    {
      id: 'womens-rights',
      name: 'Rights of Women',
      icon: 'users',
      shortDesc: 'Legal safeguards covering domestic violence protection, workplace safety, maternity benefits, and equality.',
      articleRange: 'Constitutional & Statutory Safeguards'
    },
    {
      id: 'childrens-rights',
      name: "Children's Rights",
      icon: 'book-open',
      shortDesc: 'Right to free education, protection against child labour, and protection from abuse and exploitation.',
      articleRange: 'Article 21A, Article 24 & Child Laws'
    },
    {
      id: 'labour-rights',
      name: 'Labour and Employment Rights',
      icon: 'briefcase',
      shortDesc: 'Safeguards for fair wages, safe working conditions, social security, and protection from forced labour.',
      articleRange: 'Article 23 & Labour Statutes'
    },
    {
      id: 'senior-citizens',
      name: 'Rights of Senior Citizens',
      icon: 'heart-handshake',
      shortDesc: 'Maintenance, welfare, property safeguards, and dignity protections for elderly parents and senior citizens.',
      articleRange: 'Senior Citizens Act, 2007'
    },
    {
      id: 'rti',
      name: 'Right to Information',
      icon: 'file-text',
      shortDesc: 'Citizen right to seek official records and promote transparency and accountability in public authorities.',
      articleRange: 'RTI Act, 2005'
    },
    {
      id: 'other-rights',
      name: 'Other Citizen Rights',
      icon: 'scale',
      shortDesc: 'Equal justice and free legal aid, rights during arrest, and access to e-Courts judicial services.',
      articleRange: 'Article 39A, Article 22 & Statutory Rights'
    }
  ];

  var rightsTopics = [
    {
      id: 'fr-equality',
      categoryId: 'fundamental-rights',
      featured: true,
      title: 'Right to Equality & Non-Discrimination',
      summary: 'Every person is equal before the law, and the State cannot discriminate on grounds of religion, race, caste, sex, or place of birth.',
      explanation: 'The Right to Equality ensures that laws apply equally to all people without arbitrary favouritism. It prohibits discrimination in public places and public employment, and abolishes untouchability in every form.',
      legalProvision: 'Constitution of India — Part III, Articles 14 to 18 (Equality before law, prohibition of discrimination, equality of opportunity in public employment, abolition of untouchability).',
      practicalAwareness: [
        'Public spaces, educational institutions, and government services must be accessible without unlawful discrimination.',
        'Any practice of untouchability is an offence punishable in accordance with law under Article 17.',
        'For violation of Fundamental Rights, citizens can approach the High Court (Article 226) or the Supreme Court (Article 32).'
      ],
      officialSourceName: 'India Code — Constitution of India',
      officialSourceUrl: 'https://www.indiacode.nic.in/',
      keywords: ['equality', 'article 14', 'article 15', 'discrimination', 'untouchability', 'fundamental rights']
    },
    {
      id: 'fr-life-liberty',
      categoryId: 'fundamental-rights',
      featured: true,
      title: 'Right to Life, Personal Liberty & Freedom',
      summary: 'No person can be deprived of life or personal liberty except according to a fair, just, and reasonable procedure established by law.',
      explanation: 'Article 21 is one of the broadest protections in the Indian Constitution. Over decades, courts have interpreted the Right to Life to include the right to live with human dignity, clean environment, privacy, and timely access to justice.',
      legalProvision: 'Constitution of India — Articles 19 (Six Freedoms) and 21 (Protection of life and personal liberty).',
      practicalAwareness: [
        'Article 19 guarantees citizens freedom of speech and expression, peaceful assembly, association, movement, residence, and profession, subject to reasonable legal restrictions.',
        'Personal liberty cannot be curtailed arbitrarily without lawful authority and due procedure.',
        'Free legal aid for those who cannot afford representation has been recognised as essential to fair procedure under Article 21.'
      ],
      officialSourceName: 'India Code — Digital Repository of Laws',
      officialSourceUrl: 'https://www.indiacode.nic.in/',
      keywords: ['life', 'liberty', 'freedom', 'speech', 'article 21', 'article 19', 'fundamental rights', 'privacy']
    },
    {
      id: 'fr-remedies',
      categoryId: 'fundamental-rights',
      featured: false,
      title: 'Right to Constitutional Remedies',
      summary: 'Citizens have a guaranteed constitutional right to approach the Supreme Court or High Courts to enforce violated Fundamental Rights.',
      explanation: 'Rights are meaningful only when they can be enforced. Article 32 empowers individuals to petition the Supreme Court directly when a Fundamental Right is infringed, while Article 226 gives High Courts wide writ jurisdiction.',
      legalProvision: 'Constitution of India — Article 32 (Supreme Court) and Article 226 (High Courts) — Writs of Habeas Corpus, Mandamus, Prohibition, Certiorari, and Quo Warranto.',
      practicalAwareness: [
        'Habeas Corpus is used to challenge unlawful detention and require that a detained person be brought before a court.',
        'Public Interest Litigation (PIL) has historically allowed socially spirited citizens to bring systemic rights violations before courts.',
        'Eligible individuals can request free legal aid through Legal Services Authorities before initiating court proceedings.'
      ],
      officialSourceName: 'Department of Justice — Government of India',
      officialSourceUrl: 'https://doj.gov.in/',
      keywords: ['article 32', 'article 226', 'writ', 'habeas corpus', 'remedies', 'fundamental rights', 'supreme court']
    },
    {
      id: 'cr-act-2019',
      categoryId: 'consumer-rights',
      featured: true,
      title: 'Protection Against Defective Goods & Deficient Services',
      summary: 'Consumers have the right to safe products, accurate information, fair pricing, and redressal for defective goods or poor services.',
      explanation: 'The Consumer Protection Act, 2019 protects buyers of goods and users of services—including online e-commerce purchases—against unfair trade practices, misleading advertisements, and overcharging.',
      legalProvision: 'Consumer Protection Act, 2019 (District, State, and National Consumer Disputes Redressal Commissions; Central Consumer Protection Authority).',
      practicalAwareness: [
        'Always retain bills, invoices, warranty cards, order confirmations, and screenshots of faulty products or service failures.',
        'You can register consumer grievances or seek pre-litigation guidance through the National Consumer Helpline (INGRAM).',
        'Consumer Commissions also provide mediation cells for faster, amicable dispute settlement.'
      ],
      officialSourceName: 'National Consumer Helpline (consumerhelpline.gov.in)',
      officialSourceUrl: 'https://consumerhelpline.gov.in/',
      keywords: ['consumer', 'refund', 'defective', 'ecommerce', 'online shopping', 'scam', 'complaint', '2019']
    },
    {
      id: 'cr-ecommerce',
      categoryId: 'consumer-rights',
      featured: false,
      title: 'E-Commerce & Unfair Trade Practice Safeguards',
      summary: 'Online marketplaces and sellers must disclose seller details, return policies, and total prices transparently without hidden charges.',
      explanation: 'Digital transactions and online shopping fall squarely within the Consumer Protection Act, 2019. Consumers can file complaints from their place of residence or work, making redressal easier for online purchases.',
      legalProvision: 'Consumer Protection Act, 2019 & Consumer Protection (E-Commerce) Rules, 2020.',
      practicalAwareness: [
        'Check seller identity, cancellation terms, and total price breakdown before confirming online payments.',
        'Complaints can be filed based on where the consumer resides or works, not only where the seller is headquartered.',
        'Report misleading advertisements or fake reviews on official consumer grievance portals.'
      ],
      officialSourceName: 'National Consumer Helpline (INGRAM)',
      officialSourceUrl: 'https://consumerhelpline.gov.in/',
      keywords: ['ecommerce', 'online', 'delivery', 'consumer rights', 'unfair trade', 'hidden charges']
    },
    {
      id: 'wr-domestic-violence',
      categoryId: 'womens-rights',
      featured: true,
      title: 'Protection Against Domestic Violence',
      summary: 'Women facing physical, emotional, verbal, sexual, or economic abuse in a domestic relationship can seek legal protection orders.',
      explanation: 'The law recognises domestic abuse broadly—not just physical harm—and enables aggrieved women to seek protection orders, residence rights in a shared household, and monetary relief through Magistrates.',
      legalProvision: 'Protection of Women from Domestic Violence Act, 2005 (PWDVA).',
      practicalAwareness: [
        'Women are entitled to free legal aid regardless of income under Section 12(c) of the Legal Services Authorities Act, 1987.',
        'Assistance can be sought through Protection Officers, One Stop Centres, local police, or District Legal Services Authorities (DLSA).',
        'The National Commission for Women (NCW) also operates online complaint registration on its official portal.'
      ],
      officialSourceName: 'National Commission for Women (ncw.gov.in)',
      officialSourceUrl: 'https://www.ncw.gov.in/',
      keywords: ['women', 'domestic violence', 'protection', 'abuse', 'maintenance', 'pwdva']
    },
    {
      id: 'wr-workplace',
      categoryId: 'womens-rights',
      featured: false,
      title: 'Workplace Safety & Maternity Protections',
      summary: 'Women have a legal right to a safe working environment free from sexual harassment and statutory maternity leave protections.',
      explanation: 'Every workplace with 10 or more employees is required to constitute an Internal Complaints Committee (ICC) to address sexual harassment complaints. Eligible women employees also receive paid maternity leave and job protection.',
      legalProvision: 'Sexual Harassment of Women at Workplace (Prevention, Prohibition and Redressal) Act, 2013 (POSH Act) & Maternity Benefit Act, 1961 (as amended in 2017).',
      practicalAwareness: [
        'Where an organisation has fewer than 10 employees or the complaint is against the employer, women can approach the district Local Committee (LC).',
        'Complaints under the POSH Act are handled confidentially by the designated committee.',
        'Paid maternity leave of up to 26 weeks is provided for eligible women employees for the first two surviving children under the Maternity Benefit Act.'
      ],
      officialSourceName: 'National Commission for Women / India Code',
      officialSourceUrl: 'https://www.ncw.gov.in/',
      keywords: ['posh', 'workplace', 'harassment', 'maternity', 'women rights', 'icc']
    },
    {
      id: 'ch-education',
      categoryId: 'childrens-rights',
      featured: false,
      title: 'Right to Free and Compulsory Education',
      summary: 'Every child between the ages of 6 and 14 years has a Fundamental Right to free and compulsory elementary education.',
      explanation: 'Article 21A and the Right to Education (RTE) Act require neighbourhood schools and state authorities to ensure that no child is denied elementary schooling due to financial hardship or lack of documents.',
      legalProvision: 'Constitution of India — Article 21A & Right of Children to Free and Compulsory Education Act, 2009 (RTE Act).',
      practicalAwareness: [
        'Government schools provide elementary education free of tuition fees for children aged 6 to 14 years.',
        'The RTE Act prohibits screening procedures or capitation fees during admission.',
        'Violations of child education rights can be brought to local education authorities or the NCPCR.'
      ],
      officialSourceName: 'National Commission for Protection of Child Rights (ncpcr.gov.in)',
      officialSourceUrl: 'https://ncpcr.gov.in/',
      keywords: ['child', 'education', 'rte', 'school', 'article 21a', 'children rights']
    },
    {
      id: 'ch-exploitation',
      categoryId: 'childrens-rights',
      featured: false,
      title: 'Protection Against Child Labour & Abuse',
      summary: 'Employing children below 14 years in work or adolescents in hazardous occupations is prohibited, alongside strict protection against abuse.',
      explanation: 'Indian constitutional and statutory laws prohibit child labour and establish child-friendly mechanisms for reporting and addressing neglect, trafficking, or sexual offences against minors.',
      legalProvision: 'Article 24 of the Constitution; Child and Adolescent Labour (Prohibition and Regulation) Act, 1986; POCSO Act, 2012; Juvenile Justice Act, 2015.',
      practicalAwareness: [
        'Every child is entitled to free legal aid under Section 12(c) of the Legal Services Authorities Act, 1987.',
        'POCSO Act cases mandate child-friendly procedures and special courts to protect the identity and dignity of the child.',
        'Concerns regarding child rights violations can be reported via NCPCR and Child Welfare Committees (CWCs).'
      ],
      officialSourceName: 'National Commission for Protection of Child Rights',
      officialSourceUrl: 'https://ncpcr.gov.in/',
      keywords: ['child labour', 'pocso', 'article 24', 'juvenile', 'child abuse', 'children']
    },
    {
      id: 'lb-wages',
      categoryId: 'labour-rights',
      featured: true,
      title: 'Right to Fair Wages & Timely Payment',
      summary: 'Workers are legally entitled to receive at least the statutory minimum wage and timely payment without arbitrary deductions.',
      explanation: 'Indian labour laws mandate minimum wage standards notified by Central and State Governments for scheduled employments and protect workers against delayed or withheld wages.',
      legalProvision: 'Minimum Wages Act, 1948; Payment of Wages Act, 1936; Code on Wages, 2019 (Parliament enactment).',
      practicalAwareness: [
        'Keep records of appointment letters, attendance logs, salary slips, or bank transfer statements.',
        'Industrial workmen are eligible for free legal aid under Section 12(f) of the Legal Services Authorities Act, 1987.',
        'Wage disputes can be raised before Labour Commissioners or competent labour authorities.'
      ],
      officialSourceName: 'India Code — Labour & Employment Acts',
      officialSourceUrl: 'https://www.indiacode.nic.in/',
      keywords: ['wages', 'salary', 'minimum wage', 'labour', 'worker', 'employment', 'unpaid']
    },
    {
      id: 'lb-forced-labour',
      categoryId: 'labour-rights',
      featured: false,
      title: 'Prohibition of Forced Labour & Social Security',
      summary: 'Traffic in human beings, begar (forced unpaid labour), and bonded labour are strictly prohibited by the Constitution.',
      explanation: 'No worker can be coerced into working against their will or held in bonded labour to pay off debts. Eligible workers in covered establishments also have statutory social security protections such as Provident Fund.',
      legalProvision: 'Article 23 of the Constitution; Bonded Labour System (Abolition) Act, 1976; Employees’ Provident Funds and Miscellaneous Provisions Act, 1952.',
      practicalAwareness: [
        'Victims of human trafficking or forced labour (begar) are explicitly eligible for free legal aid under Section 12(b) of the LSA Act, 1987.',
        'Employees can verify PF contributions and raise grievances through official EPFO channels.',
        'Withholding identity documents or restricting movement to force work is unlawful.'
      ],
      officialSourceName: 'India Code — Constitutional & Labour Laws',
      officialSourceUrl: 'https://www.indiacode.nic.in/',
      keywords: ['forced labour', 'begar', 'article 23', 'bonded', 'pf', 'provident fund', 'worker']
    },
    {
      id: 'sc-maintenance',
      categoryId: 'senior-citizens',
      featured: false,
      title: 'Maintenance & Welfare of Parents and Senior Citizens',
      summary: 'Senior citizens and parents unable to maintain themselves can seek monthly maintenance from adult children or specified relatives.',
      explanation: 'The Senior Citizens Act, 2007 creates simple, speedy Maintenance Tribunals so elderly parents do not have to endure lengthy civil court litigation to secure basic food, shelter, healthcare, and dignity.',
      legalProvision: 'Maintenance and Welfare of Parents and Senior Citizens Act, 2007.',
      practicalAwareness: [
        'If a senior citizen transfers property on the condition of receiving basic care and the transferee neglects them, the Maintenance Tribunal may declare the transfer void.',
        'Applications before Maintenance Tribunals are designed to be simple and accessible without expensive formalities.',
        'Abandonment of a senior citizen by a caregiver responsible for them is a punishable offence under the Act.'
      ],
      officialSourceName: 'India Code — Senior Citizens Act, 2007',
      officialSourceUrl: 'https://www.indiacode.nic.in/',
      keywords: ['senior citizen', 'parents', 'elderly', 'maintenance', 'tribunal', 'property', '2007']
    },
    {
      id: 'rti-filing',
      categoryId: 'rti',
      featured: true,
      title: 'Right to Seek Information from Public Authorities',
      summary: 'Any Indian citizen can request information, documents, and inspection of records from government departments and public bodies.',
      explanation: 'Derived from the constitutional freedom of speech and expression, the RTI Act empowers citizens to ask questions about government decisions, public funds, schemes, and delays—requiring a reply ordinarily within 30 days.',
      legalProvision: 'Right to Information Act, 2005 (Sections 3, 6, 7 & 19; Central and State Information Commissions).',
      practicalAwareness: [
        'Public Information Officers (PIOs) must generally reply within 30 days, or within 48 hours if the information concerns a person’s life or liberty.',
        'Citizens need not state a personal reason for requesting information—only contact details and a clear description of the information sought.',
        'Central government RTI applications and first appeals can be filed online via rtionline.gov.in; Below Poverty Line (BPL) applicants are exempt from application fees.'
      ],
      officialSourceName: 'RTI Online Portal (rtionline.gov.in)',
      officialSourceUrl: 'https://rtionline.gov.in/',
      keywords: ['rti', 'right to information', 'pio', 'transparency', 'government records', 'appeal', '30 days']
    },
    {
      id: 'ot-legal-aid',
      categoryId: 'other-rights',
      featured: true,
      title: 'Equal Justice & Free Legal Aid',
      summary: 'The State is constitutionally mandated to ensure that opportunities for securing justice are not denied to any citizen by reason of economic or other disabilities.',
      explanation: 'Under Article 39A and the Legal Services Authorities Act, 1987, NALSA, State Legal Services Authorities (like KSLSA), and District Legal Services Authorities provide free legal representation, court-fee support, and Lok Adalat dispute resolution to eligible persons.',
      legalProvision: 'Constitution of India — Article 39A & Legal Services Authorities Act, 1987 (Section 12).',
      practicalAwareness: [
        'Call the National Legal Aid Toll-Free Helpline 15100 for general guidance on accessing legal services.',
        'Eligible categories include women, children, SC/ST members, persons with disabilities, industrial workmen, victims of disasters/trafficking, persons in custody, and low-income individuals below prescribed limits.',
        'Lok Adalats offer an amicable, cost-free forum to settle pending or pre-litigation disputes without court fees.'
      ],
      officialSourceName: 'National Legal Services Authority (nalsa.gov.in)',
      officialSourceUrl: 'https://nalsa.gov.in/',
      keywords: ['legal aid', 'nalsa', 'kslsa', 'article 39a', 'free lawyer', '15100', 'lok adalat']
    },
    {
      id: 'ot-arrest-safeguards',
      categoryId: 'other-rights',
      featured: false,
      title: 'Safeguards Against Arbitrary Arrest & Detention',
      summary: 'Any person arrested has the right to be informed of the grounds of arrest, consult a legal practitioner, and be produced before a magistrate within 24 hours.',
      explanation: 'Article 22 of the Constitution places strict procedural safeguards on arrest and detention so that police powers remain accountable to the rule of law.',
      legalProvision: 'Constitution of India — Article 22(1) & 22(2); Procedural safeguards under Indian criminal procedure law.',
      practicalAwareness: [
        'An arrested person has the right to be informed promptly of the reasons for arrest.',
        'They have the right to consult and be defended by a legal practitioner of their choice (and persons in custody are eligible for free legal aid under Section 12(g) of the LSA Act).',
        'They must be produced before the nearest magistrate within 24 hours of arrest (excluding travel time).'
      ],
      officialSourceName: 'India Code — Constitution of India',
      officialSourceUrl: 'https://www.indiacode.nic.in/',
      keywords: ['arrest', 'police', 'detention', '24 hours', 'article 22', 'magistrate', 'custody', 'bail']
    },
    {
      id: 'ot-ecourts',
      categoryId: 'other-rights',
      featured: false,
      title: 'Access to Case Status & Court Records Online',
      summary: 'Litigants and citizens can view case statuses, cause lists, and court orders across District and High Courts online.',
      explanation: 'Through the e-Courts Mission Mode Project managed by the eCommittee of the Supreme Court of India and the Department of Justice, judicial information is accessible digitally without intermediaries.',
      legalProvision: 'e-Courts Services Initiative — eCommittee, Supreme Court of India & Department of Justice.',
      practicalAwareness: [
        'Use your CNR (Case Number Record) or party name on ecourts.gov.in to check hearing dates and published orders.',
        'Citizens in rural or remote areas can also access pre-litigation guidance via Tele-Law through Common Service Centres (CSCs).'
      ],
      officialSourceName: 'e-Courts India Services (ecourts.gov.in)',
      officialSourceUrl: 'https://ecourts.gov.in/',
      keywords: ['ecourts', 'case status', 'court order', 'cause list', 'tele-law', 'cnr']
    }
  ];

  var legalAidInfo = {
    overview: {
      meaning: 'Free legal aid means providing free legal services in civil, criminal, revenue, and administrative matters to persons who are entitled under law and cannot afford the cost of legal representation or court procedures.',
      importance: 'Law and justice belong to everyone, not only those who can afford private fees. Free legal aid ensures equal access to courts, fair hearings, and constitutional protection regardless of economic or social barriers.',
      constitutionalBasis: 'Article 39A of the Constitution of India directs the State to ensure that the operation of the legal system promotes justice on a basis of equal opportunity and provides free legal aid by suitable legislation or schemes.',
      statutoryBasis: 'The Legal Services Authorities Act, 1987 created a nationwide network from the Taluk level up to the Supreme Court.'
    },
    servicesCovered: [
      'Appointing a legal aid advocate/counsel to represent eligible applicants in courts and tribunals.',
      'Payment of court fees, process fees, and expenses incurred in connection with legal proceedings.',
      'Preparation and drafting of pleadings, memos of appeal, paper books, and translation/printing of documents.',
      'Supplying certified copies of judgments, orders, notes of evidence, and other documents in legal proceedings.',
      'Pre-litigation advice, mediation, and Lok Adalat settlement support.'
    ],
    eligibilitySection12: [
      {
        title: 'Member of Scheduled Caste or Scheduled Tribe',
        detail: 'Any person belonging to a Scheduled Caste (SC) or Scheduled Tribe (ST) under Section 12(a).'
      },
      {
        title: 'Victim of Human Trafficking or Begar',
        detail: 'Victims of trafficking in human beings or forced unpaid labour (begar) as referred to in Article 23 under Section 12(b).'
      },
      {
        title: 'Woman or Child',
        detail: 'Every woman and every child (below 18 years) is eligible under Section 12(c), irrespective of income.'
      },
      {
        title: 'Person with Disability',
        detail: 'A person with physical or mental disability as defined under applicable disability law under Section 12(d).'
      },
      {
        title: 'Person in Circumstances of Undeserved Want',
        detail: 'Victims of mass disaster, ethnic violence, caste atrocity, flood, drought, earthquake, or industrial disaster under Section 12(e).'
      },
      {
        title: 'Industrial Workman',
        detail: 'An industrial workman as defined under applicable industrial law under Section 12(f).'
      },
      {
        title: 'Person in Custody',
        detail: 'Persons in custody (including protective homes, juvenile homes, or psychiatric hospitals) under Section 12(g).'
      },
      {
        title: 'Low Annual Income Threshold',
        detail: 'Persons whose annual income is below the limit prescribed by the respective State Government (or prescribed limit for Supreme Court matters) under Section 12(h).'
      }
    ],
    applicationSteps: [
      {
        step: 1,
        title: 'Identify the Appropriate Authority',
        detail: 'Approach the Taluk Legal Services Committee (TLSC), District Legal Services Authority (DLSA) at the District Court complex, State Legal Services Authority (SLSA), or NALSA online portal.'
      },
      {
        step: 2,
        title: 'Call Helpline or Visit Front Office',
        detail: 'You may call NALSA’s National Toll-Free Helpline 15100 for general assistance or visit the Legal Aid Front Office / Legal Aid Defense Counsel office at your local court.'
      },
      {
        step: 3,
        title: 'Submit Application & Basic Documents',
        detail: 'Submit a simple application stating your case details and category under Section 12 (plus an income affidavit where claiming under the income threshold).'
      },
      {
        step: 4,
        title: 'Official Review & Prima Facie Assessment',
        detail: 'The concerned Legal Services Authority independently verifies eligibility and assesses whether there is a prima facie case under Section 13 before assigning legal aid.'
      }
    ],
    authorities: [
      {
        id: 'nalsa',
        name: 'National Legal Services Authority (NALSA)',
        role: 'Apex national body constituted under the Legal Services Authorities Act, 1987.',
        description: 'Formulates policies, principles, and nationwide legal aid schemes, monitors State Legal Services Authorities, and organises National Lok Adalats.',
        website: 'https://nalsa.gov.in/',
        helpline: '15100 (National Toll-Free Legal Aid Helpline)',
        email: 'nalsa-dla@nic.in',
        phones: '011-23382778, 011-23382121',
        address: 'B-Block, Ground Floor, New Additional Building Complex, Supreme Court of India, New Delhi - 110001'
      },
      {
        id: 'kslsa',
        name: 'Karnataka State Legal Services Authority (KSLSA)',
        role: 'State-level statutory authority implementing free legal services across Karnataka.',
        description: 'Coordinates District Legal Services Authorities (DLSAs) and Taluk Legal Services Committees across Karnataka, conducts legal literacy camps, and facilitates Lok Adalats.',
        website: 'https://karnataka.nalsa.gov.in/',
        helpline: '15100 (National Legal Aid Helpline)',
        email: 'mskar-slsa@hck.gov.in',
        phones: '080-22111730, 080-22111729, 080-22111875, 080-22111716',
        address: '1st Floor, "Nyaya Degula" Building, H. Siddaiah Road, Bengaluru - 560 027, Karnataka'
      }
    ]
  };

  var resources = [
    {
      id: 'res-nalsa',
      category: 'legal-services',
      categoryLabel: 'Legal Services Authorities',
      name: 'National Legal Services Authority (NALSA)',
      description: 'Apex statutory authority providing free legal services, legal awareness programmes, and National Lok Adalats across India.',
      url: 'https://nalsa.gov.in/',
      contacts: [
        { type: 'helpline', label: 'National Toll-Free Helpline: 15100' },
        { type: 'phone', label: 'Office: 011-23382778, 011-23382121' },
        { type: 'email', label: 'Email: nalsa-dla@nic.in' },
        { type: 'address', label: 'B-Block, Ground Floor, New Additional Building Complex, Supreme Court of India, New Delhi - 110001' }
      ]
    },
    {
      id: 'res-kslsa',
      category: 'legal-services',
      categoryLabel: 'Legal Services Authorities',
      name: 'Karnataka State Legal Services Authority (KSLSA)',
      description: 'State Legal Services Authority for Karnataka overseeing District DLSAs, Taluk committees, legal aid clinics, and state Lok Adalats.',
      url: 'https://karnataka.nalsa.gov.in/',
      contacts: [
        { type: 'phone', label: 'Office: 080-22111730, 080-22111729, 080-22111875, 080-22111716' },
        { type: 'email', label: 'Email: mskar-slsa@hck.gov.in' },
        { type: 'address', label: '1st Floor, "Nyaya Degula" Building, H. Siddaiah Road, Bengaluru - 560 027, Karnataka' }
      ]
    },
    {
      id: 'res-doj',
      category: 'ministry-justice',
      categoryLabel: 'Ministry & Justice Portals',
      name: 'Department of Justice (Ministry of Law & Justice)',
      description: 'Official central government department administering judicial reforms, Access to Justice (DISHA) programmes, Tele-Law, and citizen justice initiatives.',
      url: 'https://doj.gov.in/',
      contacts: [
        { type: 'info', label: 'Official portal includes links to Tele-Law, Nyaya Bandhu, and Justice initiatives.' }
      ]
    },
    {
      id: 'res-nyaya-bandhu',
      categoryId: 'ministry-justice',
      category: 'ministry-justice',
      categoryLabel: 'Ministry & Justice Portals',
      name: 'Nyaya Bandhu (Pro Bono Legal Services — DoJ)',
      description: 'Department of Justice platform under DISHA connecting eligible marginalised beneficiaries with registered volunteer pro bono advocates.',
      url: 'https://www.probono-doj.in/',
      contacts: [
        { type: 'info', label: 'Refer to the official Nyaya Bandhu portal for programme registration and official contact details.' }
      ]
    },
    {
      id: 'res-indiacode',
      category: 'legislation-courts',
      categoryLabel: 'Legislation & Courts',
      name: 'India Code (Digital Repository of Laws)',
      description: 'Official single-window national repository of all Central and State Acts, updated legislation, rules, regulations, and notifications.',
      url: 'https://www.indiacode.nic.in/',
      contacts: [
        { type: 'info', label: 'Use India Code to read the exact official text of the Constitution and Indian Acts.' }
      ]
    },
    {
      id: 'res-ecourts',
      category: 'legislation-courts',
      categoryLabel: 'Legislation & Courts',
      name: 'e-Courts India Services',
      description: 'Official judicial portal by the eCommittee, Supreme Court of India for checking case status, cause lists, court orders, and district court information.',
      url: 'https://ecourts.gov.in/',
      contacts: [
        { type: 'info', label: 'Search District and High Court case details online using CNR number or party name.' }
      ]
    },
    {
      id: 'res-consumer',
      category: 'helplines-commissions',
      categoryLabel: 'Citizen Helplines & Commissions',
      name: 'National Consumer Helpline (INGRAM)',
      description: 'Official portal by the Department of Consumer Affairs for consumer awareness and registering grievances on defective goods, services, and e-commerce.',
      url: 'https://consumerhelpline.gov.in/',
      contacts: [
        { type: 'info', label: 'Check the official portal for verified toll-free helpline numbers and online grievance filing.' }
      ]
    },
    {
      id: 'res-rti',
      category: 'helplines-commissions',
      categoryLabel: 'Citizen Helplines & Commissions',
      name: 'RTI Online Portal (Central Public Authorities)',
      description: 'Official portal enabling Indian citizens to file online Right to Information (RTI) applications and first appeals to Central Government public authorities.',
      url: 'https://rtionline.gov.in/',
      contacts: [
        { type: 'info', label: 'State-level public authorities maintain separate State RTI portals or offline PIO procedures.' }
      ]
    },
    {
      id: 'res-ncw',
      category: 'helplines-commissions',
      categoryLabel: 'Citizen Helplines & Commissions',
      name: 'National Commission for Women (NCW)',
      description: 'Statutory national body dedicated to safeguarding constitutional and legal rights of women and addressing complaints of rights violations.',
      url: 'https://www.ncw.gov.in/',
      contacts: [
        { type: 'info', label: 'Visit the official NCW website for verified complaint cell links and current helpline numbers.' }
      ]
    },
    {
      id: 'res-ncpcr',
      category: 'helplines-commissions',
      categoryLabel: 'Citizen Helplines & Commissions',
      name: 'National Commission for Protection of Child Rights (NCPCR)',
      description: 'Statutory commission monitoring protection of child rights and implementation of laws including RTE, POCSO, and Juvenile Justice.',
      url: 'https://ncpcr.gov.in/',
      contacts: [
        { type: 'info', label: 'Visit the official NCPCR website for child rights complaint mechanisms and state commissions.' }
      ]
    }
  ];

  var faqs = [
    {
      id: 'faq-what-is-legal-aid',
      category: 'legal-aid-basics',
      categoryLabel: 'Legal Aid Basics',
      featured: true,
      question: 'What is legal aid?',
      answer: [
        'Free legal aid means providing legal services free of cost to eligible citizens who cannot afford the expenses of legal representation or court procedures.',
        'Under the Legal Services Authorities Act, 1987, free legal services can include appointing an advocate, paying court and drafting fees, supplying certified copies of orders, and offering pre-litigation advice or mediation through Lok Adalats.'
      ]
    },
    {
      id: 'faq-who-can-apply',
      category: 'eligibility-process',
      categoryLabel: 'Eligibility & Process',
      featured: true,
      question: 'Who can apply for free legal aid?',
      answer: [
        'Under Section 12 of the Legal Services Authorities Act, 1987, eligible categories include: members of Scheduled Castes or Scheduled Tribes, women, children, persons with disabilities, industrial workmen, victims of human trafficking or begar, victims of mass disasters or ethnic/caste violence, persons in custody, and individuals whose annual income is below the limit prescribed by the relevant State Government (or Supreme Court rules).',
        'Please note: This portal provides general awareness only and does not determine eligibility. Official eligibility and prima facie case merit (Section 13) are decided solely by the concerned Legal Services Authority.'
      ]
    },
    {
      id: 'faq-where-find-services',
      category: 'eligibility-process',
      categoryLabel: 'Eligibility & Process',
      featured: true,
      question: 'Where can I find legal-aid services in India?',
      answer: [
        'You can approach your nearest Taluk Legal Services Committee (TLSC), District Legal Services Authority (DLSA) located in District Court complexes, or your State Legal Services Authority (such as KSLSA in Karnataka).',
        'You can also visit the National Legal Services Authority website (nalsa.gov.in) or call the National Legal Aid Toll-Free Helpline 15100 for guidance on locating official legal aid offices.'
      ]
    },
    {
      id: 'faq-what-is-nalsa',
      category: 'legal-aid-basics',
      categoryLabel: 'Legal Aid Basics',
      featured: true,
      question: 'What is NALSA?',
      answer: [
        'NALSA stands for the National Legal Services Authority, constituted under the Legal Services Authorities Act, 1987 to give effect to Article 39A of the Constitution of India.',
        'NALSA lays down nationwide policies and schemes for free legal aid, coordinates State and District Legal Services Authorities, promotes legal literacy, and organises National Lok Adalats.'
      ]
    },
    {
      id: 'faq-info-vs-advice',
      category: 'about-portal',
      categoryLabel: 'About This Portal',
      featured: false,
      question: 'What is the difference between legal information and legal advice?',
      answer: [
        'Legal information explains general laws, constitutional rights, statutory provisions, and official procedures in plain language so citizens know what rights and institutions exist.',
        'Legal advice involves applying specific laws to an individual’s personal facts, strategy, or court case—which can only be provided by a qualified legal practitioner or authorised legal aid counsel. This portal provides general legal information and awareness only, not professional legal advice.'
      ]
    },
    {
      id: 'faq-official-resources',
      category: 'rights-portals',
      categoryLabel: 'Rights & Portals',
      featured: false,
      question: 'How can I find official legal resources?',
      answer: [
        'Always rely on verified ".gov.in" and ".nic.in" portals. For statutory text of Central and State Acts, visit India Code (indiacode.nic.in). For free legal aid policies, visit NALSA (nalsa.gov.in) or your State Legal Services Authority such as KSLSA (karnataka.nalsa.gov.in).',
        'You can explore our Contact & Resources page for direct clickable links to official Indian justice, consumer, RTI, women, and child rights portals.'
      ]
    },
    {
      id: 'faq-connect-lawyers',
      category: 'about-portal',
      categoryLabel: 'About This Portal',
      featured: false,
      question: 'Does this website provide legal representation or directly connect me to a lawyer?',
      answer: [
        'No. This is an informational awareness portal developed as a college community project. It does not provide legal representation, determine your eligibility, or directly assign or connect you to a lawyer.',
        'To apply for a free legal aid advocate or legal representation, please contact an official Legal Services Authority (NALSA / KSLSA / your local DLSA) or the Department of Justice’s official programmes.'
      ]
    },
    {
      id: 'faq-lok-adalat',
      category: 'legal-aid-basics',
      categoryLabel: 'Legal Aid Basics',
      featured: false,
      question: 'What is a Lok Adalat?',
      answer: [
        'Lok Adalat ("People’s Court") is an alternative dispute resolution forum under the Legal Services Authorities Act, 1987 where disputes pending in court or at the pre-litigation stage are settled amicably through compromise.',
        'There is no court fee payable when a matter is filed in a Lok Adalat, and if a pending court case is settled there, the court fee already paid is refunded as provided by law.'
      ]
    },
    {
      id: 'faq-file-rti',
      category: 'rights-portals',
      categoryLabel: 'Rights & Portals',
      featured: false,
      question: 'How does the Right to Information (RTI) work?',
      answer: [
        'Under the RTI Act, 2005, any Indian citizen can request information held by a public authority by submitting an application to the Public Information Officer (PIO) along with any applicable fee (BPL citizens are exempt).',
        'For Central Government departments, applications can be submitted online via rtionline.gov.in. Replies are generally required within 30 days (or 48 hours in matters concerning life and liberty).'
      ]
    },
    {
      id: 'faq-consumer-complaint',
      category: 'rights-portals',
      categoryLabel: 'Rights & Portals',
      featured: false,
      question: 'Where can I learn about filing a consumer complaint?',
      answer: [
        'Under the Consumer Protection Act, 2019, consumers can seek redressal against defective goods, deficient services, or unfair e-commerce practices through the National Consumer Helpline (consumerhelpline.gov.in) or by approaching District, State, or National Consumer Commissions.',
        'Keep invoices, receipts, warranty terms, and written correspondence as supporting records.'
      ]
    }
  ];

  var chatbotIntents = [
    {
      id: 'intent-greeting',
      keywords: ['hello', 'hi', 'hey', 'namaste', 'help', 'start'],
      response: 'Hello! I am the Legal Awareness Assistant (demo using local portal information). You can ask me about Fundamental Rights, Free Legal Aid, NALSA, KSLSA, Consumer Rights, RTI, or official government portals.',
      links: [
        { label: 'Know Your Rights', href: 'rights.html' },
        { label: 'Free Legal Aid', href: 'legal-aid.html' }
      ]
    },
    {
      id: 'intent-legal-aid',
      keywords: ['legal aid', 'free legal', 'free lawyer', 'eligibility', 'eligible', 'section 12', 'apply', 'lok adalat'],
      response: 'Free legal aid in India is provided under Article 39A and the Legal Services Authorities Act, 1987. Eligible groups under Section 12 include women, children, SC/ST members, persons with disabilities, industrial workmen, victims of trafficking/disasters, persons in custody, and low-income individuals below prescribed limits. Official eligibility is decided by NALSA, State LSAs (such as KSLSA), or District LSAs—not by this website. Call 15100 for the National Legal Aid Toll-Free Helpline.',
      links: [
        { label: 'Explore Free Legal Aid', href: 'legal-aid.html' },
        { label: 'Visit NALSA', href: 'https://nalsa.gov.in/', external: true }
      ]
    },
    {
      id: 'intent-nalsa-kslsa',
      keywords: ['nalsa', 'kslsa', 'karnataka', 'helpline', '15100', 'contact'],
      response: 'NALSA (National Legal Services Authority) oversees free legal services across India (Toll-Free Helpline: 15100, website: nalsa.gov.in). In Karnataka, the Karnataka State Legal Services Authority (KSLSA) operates from Bengaluru (karnataka.nalsa.gov.in, email: mskar-slsa@hck.gov.in).',
      links: [
        { label: 'Free Legal Aid Page', href: 'legal-aid.html' },
        { label: 'Contact & Resources', href: 'resources.html' }
      ]
    },
    {
      id: 'intent-fundamental',
      keywords: ['fundamental', 'constitution', 'article 14', 'article 19', 'article 21', 'article 32', 'equality', 'freedom'],
      response: 'Fundamental Rights (Articles 14–32, Part III of the Constitution of India) include the Right to Equality, Right to Freedom (including Article 21 Right to Life & Personal Liberty), Right against Exploitation, Freedom of Religion, Cultural & Educational Rights, and Right to Constitutional Remedies (Article 32).',
      links: [
        { label: 'View Fundamental Rights', href: 'rights.html?category=fundamental-rights' },
        { label: 'India Code', href: 'https://www.indiacode.nic.in/', external: true }
      ]
    },
    {
      id: 'intent-consumer',
      keywords: ['consumer', 'refund', 'defective', 'product', 'service', 'ecommerce', 'shopping', 'scam'],
      response: 'The Consumer Protection Act, 2019 safeguards consumers against defective goods, deficient services, misleading ads, and unfair e-commerce practices. You can explore consumer rights on our portal or visit the official National Consumer Helpline (consumerhelpline.gov.in).',
      links: [
        { label: 'Consumer Rights', href: 'rights.html?category=consumer-rights' },
        { label: 'Consumer Helpline', href: 'https://consumerhelpline.gov.in/', external: true }
      ]
    },
    {
      id: 'intent-rti',
      keywords: ['rti', 'information', 'pio', 'government record', 'transparency'],
      response: 'Under the Right to Information Act, 2005, Indian citizens can request official records from public authorities. Public Information Officers normally reply within 30 days (48 hours for life/liberty matters). Central RTI requests can be filed online at rtionline.gov.in.',
      links: [
        { label: 'Right to Information Guide', href: 'rights.html?category=rti' },
        { label: 'RTI Online Portal', href: 'https://rtionline.gov.in/', external: true }
      ]
    },
    {
      id: 'intent-women',
      keywords: ['women', 'domestic violence', 'posh', 'harassment', 'maternity', 'ncw'],
      response: 'Legal safeguards for women include the Protection of Women from Domestic Violence Act, 2005, the POSH Act, 2013 for workplace safety, and the Maternity Benefit Act. Women are also eligible for free legal aid under Section 12(c) of the Legal Services Authorities Act, 1987.',
      links: [
        { label: 'Rights of Women', href: 'rights.html?category=womens-rights' },
        { label: 'NCW Website', href: 'https://www.ncw.gov.in/', external: true }
      ]
    },
    {
      id: 'intent-children',
      keywords: ['child', 'children', 'school', 'education', 'rte', 'pocso', 'child labour'],
      response: 'Children in India are protected by Article 21A (Right to Free and Compulsory Education for ages 6–14), Article 24 (prohibition of hazardous child labour), the POCSO Act, 2012, and the Juvenile Justice Act, 2015. Every child is also eligible for free legal aid.',
      links: [
        { label: "Children's Rights", href: 'rights.html?category=childrens-rights' },
        { label: 'NCPCR Portal', href: 'https://ncpcr.gov.in/', external: true }
      ]
    },
    {
      id: 'intent-labour',
      keywords: ['labour', 'labor', 'wage', 'salary', 'worker', 'employer', 'pf', 'employment'],
      response: 'Labour protections cover minimum wages, timely payment of salaries, prohibition of forced labour (Article 23), and social security schemes. Industrial workmen are eligible for free legal aid under Section 12(f) of the Legal Services Authorities Act, 1987.',
      links: [
        { label: 'Labour Rights', href: 'rights.html?category=labour-rights' }
      ]
    },
    {
      id: 'intent-senior',
      keywords: ['senior', 'elderly', 'parents', 'old age', 'maintenance'],
      response: 'Under the Maintenance and Welfare of Parents and Senior Citizens Act, 2007, senior citizens and parents unable to maintain themselves can seek maintenance orders and property protection through Maintenance Tribunals.',
      links: [
        { label: 'Rights of Senior Citizens', href: 'rights.html?category=senior-citizens' }
      ]
    },
    {
      id: 'intent-arrest',
      keywords: ['arrest', 'police', 'custody', 'detention', 'bail', 'magistrate', 'article 22'],
      response: 'Under Article 22 of the Constitution, an arrested person has the right to know the grounds of arrest, consult a legal practitioner, and be produced before a magistrate within 24 hours (excluding travel time). Persons in custody are also eligible for free legal aid.',
      links: [
        { label: 'Other Citizen Rights', href: 'rights.html?category=other-rights' }
      ]
    },
    {
      id: 'intent-resources',
      keywords: ['resource', 'portal', 'website', 'indiacode', 'doj', 'ecourts', 'official'],
      response: 'You can find verified Indian government portals including NALSA, KSLSA, Department of Justice (doj.gov.in), India Code (indiacode.nic.in), e-Courts, National Consumer Helpline, and RTI Online on our Contact & Resources page.',
      links: [
        { label: 'Contact & Resources', href: 'resources.html' },
        { label: 'FAQ Page', href: 'faq.html' }
      ]
    }
  ];

  window.LegalAidPortal.Data = {
    categories: categories,
    rightsTopics: rightsTopics,
    legalAidInfo: legalAidInfo,
    resources: resources,
    faqs: faqs,
    chatbotIntents: chatbotIntents
  };
})();
