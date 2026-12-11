-- ============================================================================
-- Legal Aid & Rights Awareness Portal - Verified Seed Data (MySQL 8)
-- ============================================================================

INSERT IGNORE INTO categories (id, name, slug, description, icon, article_range) VALUES
(1, 'Fundamental Rights', 'fundamental-rights', 'Basic constitutional rights protected under Part III of the Constitution of India.', 'shield', 'Articles 14 - 32'),
(2, 'Consumer Rights', 'consumer-rights', 'Citizen safeguards for defective goods, deficient services, and online purchases.', 'shopping-bag', 'Consumer Protection Act, 2019'),
(3, 'Rights of Women', 'womens-rights', 'Legal protections for workplace dignity, maternity support, and domestic safety.', 'users', 'Constitutional & Statutory Laws'),
(4, 'Children''s Rights', 'childrens-rights', 'Free elementary schooling and safeguards against child labour and abuse.', 'book-open', 'Article 21A, Article 24 & Child Laws'),
(5, 'Labour and Employment Rights', 'labour-rights', 'Fair wages, timely pay, social security, and ban on forced labour.', 'briefcase', 'Article 23 & Labour Acts'),
(6, 'Rights of Senior Citizens', 'senior-citizens', 'Maintenance support and property protections for parents and elderly citizens.', 'heart-handshake', 'Senior Citizens Act, 2007'),
(7, 'Right to Information', 'rti', 'Access to government records and public authority transparency.', 'file-text', 'RTI Act, 2005'),
(8, 'Other Citizen Rights', 'other-rights', 'Equal justice, free legal aid, arrest safeguards, and online court records.', 'scale', 'Article 39A & Article 22');

INSERT IGNORE INTO rights_topics (
    id, category_id, title, slug, summary, simple_explanation, legal_provision,
    awareness_info, official_source_name, source_url, keywords, featured, verified
) VALUES
(1, 1, 'Right to Equality & Non-Discrimination', 'fr-equality',
 'Equality before the law and ban on unlawful discrimination.',
 'Indian law treats citizens equally without discrimination based on religion, race, caste, sex, or place of birth, and abolishes untouchability.',
 'Constitution of India - Articles 14 to 18.',
 'Public services and spaces must follow equal access rules.\nUntouchability in any form is punishable under Article 17.\nCitizens can approach High Courts (Article 226) or the Supreme Court (Article 32).',
 'India Code', 'https://www.indiacode.nic.in/', 'equality, article 14, discrimination, fundamental rights', TRUE, TRUE),

(2, 1, 'Right to Life, Personal Liberty & Freedom', 'fr-life-liberty',
 'Protection of life, dignity, and personal freedom under fair legal procedure.',
 'No person may lose life or personal liberty except through fair, lawful procedure. Courts also recognise privacy, dignity, and free legal aid under Article 21.',
 'Constitution of India - Articles 19 and 21.',
 'Article 19 protects speech, peaceful assembly, movement, and profession subject to reasonable limits.\nArbitrary detention without lawful procedure is prohibited.',
 'India Code', 'https://www.indiacode.nic.in/', 'life, liberty, freedom, article 21, article 19', TRUE, TRUE),

(3, 1, 'Right to Constitutional Remedies', 'fr-remedies',
 'Right to petition courts directly when Fundamental Rights are violated.',
 'Citizens can approach the Supreme Court or High Courts for writs such as Habeas Corpus and Mandamus to enforce Fundamental Rights.',
 'Constitution of India - Articles 32 and 226.',
 'Habeas Corpus challenges unlawful detention.\nEligible applicants can request free legal aid before filing petitions.',
 'Department of Justice', 'https://doj.gov.in/', 'article 32, writ, remedies, supreme court', FALSE, TRUE),

(4, 2, 'Consumer Protection & Online Shopping Safeguards', 'cr-act-2019',
 'Redressal for faulty goods, poor services, and e-commerce disputes.',
 'Buyers of goods and services, including online shoppers, are protected against unfair trade practices, hidden charges, and misleading ads.',
 'Consumer Protection Act, 2019.',
 'Save invoices, receipts, and screenshots of faulty items.\nGrievances can be raised via the National Consumer Helpline.',
 'National Consumer Helpline', 'https://consumerhelpline.gov.in/', 'consumer, refund, defective, ecommerce, 2019', TRUE, TRUE),

(5, 3, 'Protection Against Domestic Violence', 'wr-domestic-violence',
 'Legal protection orders and relief against domestic abuse.',
 'Women facing physical, emotional, verbal, sexual, or economic abuse in a domestic relationship can seek protection and residence orders.',
 'Protection of Women from Domestic Violence Act, 2005.',
 'Every woman qualifies for free legal aid under Section 12(c) of the LSA Act, 1987.\nHelp is available via Protection Officers, DLSAs, and NCW.',
 'National Commission for Women', 'https://www.ncw.gov.in/', 'women, domestic violence, protection, pwdva', TRUE, TRUE),

(6, 3, 'Workplace Safety & Maternity Benefits', 'wr-workplace',
 'Safe workplace redressal committees and statutory maternity leave.',
 'Organisations with 10 or more staff must maintain an Internal Complaints Committee for workplace harassment, while eligible employees receive paid maternity leave.',
 'POSH Act, 2013 & Maternity Benefit Act, 1961.',
 'District Local Committees handle smaller workplaces.\nPOSH inquiries follow confidential procedures.',
 'National Commission for Women', 'https://www.ncw.gov.in/', 'posh, workplace, harassment, maternity', FALSE, TRUE),

(7, 4, 'Right to Free and Compulsory Education', 'ch-education',
 'Free elementary schooling for children aged 6 to 14 years.',
 'Children between 6 and 14 years are guaranteed free elementary schooling without screening tests or capitation fees.',
 'Article 21A & Right to Education Act, 2009.',
 'Government schools provide fee-free elementary education.\nReport education denials to local authorities or NCPCR.',
 'NCPCR', 'https://ncpcr.gov.in/', 'child, education, rte, school, article 21a', FALSE, TRUE),

(8, 5, 'Fair Wages & Protection Against Forced Labour', 'lb-wages',
 'Statutory minimum wages, timely salary payment, and ban on forced labour.',
 'Workers are entitled to notified minimum wages and timely pay, while human trafficking and forced unpaid labour (begar) are strictly banned.',
 'Article 23; Minimum Wages Act, 1948; Payment of Wages Act, 1936.',
 'Keep salary slips or bank records of employment.\nIndustrial workmen qualify for free legal aid under Section 12(f).',
 'India Code', 'https://www.indiacode.nic.in/', 'wages, salary, labour, forced labour, article 23', TRUE, TRUE),

(9, 6, 'Maintenance & Welfare of Senior Citizens', 'sc-maintenance',
 'Speedy Maintenance Tribunals for elderly parents and senior citizens.',
 'Parents and senior citizens unable to maintain themselves can seek monthly maintenance and property safeguards through simplified tribunals.',
 'Maintenance and Welfare of Parents and Senior Citizens Act, 2007.',
 'Conditional property transfers may be voided by the tribunal if basic care is denied.\nAbandonment of senior citizens is punishable under the Act.',
 'India Code', 'https://www.indiacode.nic.in/', 'senior citizen, parents, elderly, maintenance', FALSE, TRUE),

(10, 7, 'Right to Information (RTI)', 'rti-filing',
 'Citizen right to request public records from government bodies.',
 'Any Indian citizen may request official information from public authorities without stating a personal reason, with replies normally due in 30 days.',
 'Right to Information Act, 2005.',
 'Life-or-liberty queries require replies within 48 hours.\nCentral RTI requests can be submitted on rtionline.gov.in; BPL applicants are fee-exempt.',
 'RTI Online Portal', 'https://rtionline.gov.in/', 'rti, information, pio, transparency, 30 days', TRUE, TRUE),

(11, 8, 'Equal Justice & Free Legal Aid', 'ot-legal-aid',
 'Constitutional mandate for free legal services to eligible citizens.',
 'NALSA, State Authorities like KSLSA, and District DLSAs offer free legal counsel, fee waivers, and Lok Adalat settlement options to eligible groups.',
 'Article 39A & Legal Services Authorities Act, 1987 (Section 12).',
 'Call 15100 for the NALSA Toll-Free Helpline.\nLok Adalats resolve disputes without court fees.',
 'NALSA', 'https://nalsa.gov.in/', 'legal aid, nalsa, kslsa, article 39a, 15100, lok adalat', TRUE, TRUE),

(12, 8, 'Safeguards During Arrest & Detention', 'ot-arrest-safeguards',
 'Right to know arrest grounds, consult counsel, and appear before a magistrate within 24 hours.',
 'Article 22 restricts arbitrary arrest by requiring prompt grounds of arrest, access to legal counsel, and magistrate production within 24 hours.',
 'Constitution of India - Article 22.',
 'Persons in custody qualify for free legal aid under Section 12(g) of the LSA Act.',
 'India Code', 'https://www.indiacode.nic.in/', 'arrest, police, custody, 24 hours, article 22', FALSE, TRUE);

INSERT IGNORE INTO legal_aid_info (id, title, content, section_type, display_order, source_url, verified) VALUES
(1, 'What Free Legal Aid Means', 'Provision of free legal counsel, court fee support, and pre-litigation guidance to eligible persons under Article 39A and the Legal Services Authorities Act, 1987.', 'what is', 1, 'https://nalsa.gov.in/', TRUE),
(2, 'Why Free Legal Aid Matters', 'Ensures equal access to justice regardless of economic or social barriers and supports amicable Lok Adalat settlements.', 'why important', 2, 'https://nalsa.gov.in/', TRUE),
(3, 'Legal Counsel Representation', 'Free advocate representation before courts and tribunals for eligible applicants.', 'service covered', 1, 'https://nalsa.gov.in/', TRUE),
(4, 'Court Fees & Certified Copies', 'Coverage of court fees, drafting expenses, and certified copies of orders.', 'service covered', 2, 'https://nalsa.gov.in/', TRUE),
(5, 'SC / ST Citizens', 'Members of Scheduled Castes or Scheduled Tribes under Section 12(a).', 'eligibility', 1, 'https://nalsa.gov.in/', TRUE),
(6, 'Women and Children', 'Every woman and child under Section 12(c) of the Act.', 'eligibility', 2, 'https://nalsa.gov.in/', TRUE),
(7, 'Persons with Disabilities & Industrial Workmen', 'Covered under Section 12(d) and Section 12(f).', 'eligibility', 3, 'https://nalsa.gov.in/', TRUE),
(8, 'Low Annual Income Threshold', 'Citizens below state or Supreme Court prescribed income limits under Section 12(h). Official eligibility is decided solely by Legal Services Authorities.', 'eligibility', 4, 'https://nalsa.gov.in/', TRUE),
(9, 'Contact Local Legal Services Office', 'Approach your Taluk committee, District DLSA, KSLSA, or call 15100.', 'how to apply', 1, 'https://nalsa.gov.in/', TRUE),
(10, 'Submit Application for Review', 'Submit your application and category/income affidavit for Section 13 prima facie review by the authority.', 'how to apply', 2, 'https://nalsa.gov.in/', TRUE);

INSERT IGNORE INTO resources (id, organisation_name, description, website_url, contact_details, resource_type, category_label, verified) VALUES
(1, 'National Legal Services Authority (NALSA)', 'Apex national body for free legal aid and Lok Adalats.', 'https://nalsa.gov.in/', 'Helpline: 15100 | Email: nalsa-dla@nic.in | Phone: 011-23382778, 011-23382121 | B-Block, Ground Floor, New Additional Building Complex, Supreme Court of India, New Delhi - 110001', 'national', 'Legal Services Authorities', TRUE),
(2, 'Karnataka State Legal Services Authority (KSLSA)', 'State Legal Services Authority serving Karnataka.', 'https://karnataka.nalsa.gov.in/', 'Email: mskar-slsa@hck.gov.in | Phone: 080-22111730, 080-22111729, 080-22111875, 080-22111716 | 1st Floor, Nyaya Degula Building, H. Siddaiah Road, Bengaluru - 560 027', 'state', 'Legal Services Authorities', TRUE),
(3, 'Department of Justice', 'Ministry of Law & Justice portal hosting Tele-Law and Nyaya Bandhu initiatives.', 'https://doj.gov.in/', NULL, 'government', 'Ministry & Justice Portals', TRUE),
(4, 'India Code', 'Official national repository of Central and State Acts.', 'https://www.indiacode.nic.in/', NULL, 'government', 'Legislation & Courts', TRUE),
(5, 'Nyaya Bandhu (Pro Bono Legal Services)', 'Department of Justice pro bono legal programme under DISHA.', 'https://www.probono-doj.in/', NULL, 'government', 'Ministry & Justice Portals', TRUE),
(6, 'e-Courts India Services', 'Official portal for case status, cause lists, and court orders.', 'https://ecourts.gov.in/', NULL, 'government', 'Legislation & Courts', TRUE),
(7, 'National Consumer Helpline (INGRAM)', 'Official consumer grievance and awareness portal.', 'https://consumerhelpline.gov.in/', NULL, 'government', 'Citizen Helplines & Commissions', TRUE),
(8, 'RTI Online Portal', 'Official Central Government online RTI filing portal.', 'https://rtionline.gov.in/', NULL, 'government', 'Citizen Helplines & Commissions', TRUE),
(9, 'National Commission for Women (NCW)', 'Statutory body safeguarding women''s legal rights.', 'https://www.ncw.gov.in/', NULL, 'government', 'Citizen Helplines & Commissions', TRUE),
(10, 'National Commission for Protection of Child Rights (NCPCR)', 'Statutory body monitoring child rights protection.', 'https://ncpcr.gov.in/', NULL, 'government', 'Citizen Helplines & Commissions', TRUE);

INSERT IGNORE INTO faqs (id, question, answer, category, category_label, featured, display_order) VALUES
(1, 'What is legal aid?', 'Free legal aid provides legal counsel, court-fee support, and mediation services free of cost to eligible citizens under the Legal Services Authorities Act, 1987.', 'legal-aid-basics', 'Legal Aid Basics', TRUE, 1),
(2, 'Who can apply for free legal aid?', 'Section 12 covers SC/ST members, women, children, persons with disabilities, industrial workmen, custody detainees, disaster/trafficking victims, and low-income citizens below prescribed limits.\nOfficial eligibility is decided solely by the concerned Legal Services Authority.', 'eligibility-process', 'Eligibility & Process', TRUE, 2),
(3, 'Where can I find legal-aid services in India?', 'Visit your local Taluk Legal Services Committee, District DLSA, State SLSA (such as KSLSA), nalsa.gov.in, or call toll-free helpline 15100.', 'eligibility-process', 'Eligibility & Process', TRUE, 3),
(4, 'What is NALSA?', 'NALSA (National Legal Services Authority) is the national statutory body under Article 39A and the 1987 Act overseeing free legal aid and National Lok Adalats.', 'legal-aid-basics', 'Legal Aid Basics', TRUE, 4),
(5, 'What is the difference between legal information and legal advice?', 'Legal information explains general laws and procedures; legal advice applies law to an individual case and can only come from qualified counsel. This portal provides general awareness only.', 'about-portal', 'About This Portal', FALSE, 5),
(6, 'How can I find official legal resources?', 'Use verified .gov.in and .nic.in portals such as India Code, NALSA, Karnataka SLSA, and Department of Justice.', 'rights-portals', 'Rights & Portals', FALSE, 6);

INSERT IGNORE INTO chatbot_intents (id, intent_name, keywords, response_text, related_link_label, related_link_url, external_link) VALUES
(1, 'greeting', 'hello,hi,hey,namaste,start,help', 'Hello! Ask about Fundamental Rights, Free Legal Aid, NALSA, KSLSA, Consumer Rights, or RTI.', 'Know Your Rights', 'rights.html', FALSE),
(2, 'free_legal_aid', 'legal aid,free legal,free lawyer,eligibility,eligible,section 12,lok adalat', 'Free legal aid is provided under Article 39A and Section 12 of the LSA Act, 1987. Official eligibility is decided by Legal Services Authorities. Call 15100 for NALSA helpline.', 'Visit NALSA', 'https://nalsa.gov.in/', TRUE),
(3, 'nalsa_kslsa', 'nalsa,kslsa,karnataka,helpline,15100', 'NALSA Toll-Free Helpline is 15100 (nalsa.gov.in). Karnataka SLSA is at karnataka.nalsa.gov.in (email: mskar-slsa@hck.gov.in).', 'Visit KSLSA', 'https://karnataka.nalsa.gov.in/', TRUE),
(4, 'fundamental_rights', 'fundamental,constitution,article 14,article 19,article 21,article 32,equality,freedom', 'Fundamental Rights (Articles 14-32) protect equality, freedom, life and personal liberty, and constitutional remedies.', 'Explore India Code', 'https://www.indiacode.nic.in/', TRUE),
(5, 'consumer_rights', 'consumer,refund,defective,product,service,ecommerce', 'The Consumer Protection Act, 2019 protects buyers against faulty goods, poor services, and e-commerce disputes.', 'Consumer Helpline', 'https://consumerhelpline.gov.in/', TRUE),
(6, 'rti_act', 'rti,information,pio,transparency', 'Under the RTI Act, 2005, citizens can request public records from government bodies, normally answered within 30 days.', 'RTI Online', 'https://rtionline.gov.in/', TRUE);

INSERT IGNORE INTO quiz_questions (id, question, explanation, category) VALUES
(1, 'Which Article of the Constitution of India directs the State to provide free legal aid?', 'Article 39A promotes equal justice and free legal aid.', 'Free Legal Aid'),
(2, 'What is NALSA''s National Legal Aid Toll-Free Helpline number?', '15100 is NALSA''s national toll-free helpline.', 'Free Legal Aid'),
(3, 'Within how many days must a PIO ordinarily reply to an RTI application?', 'Section 7 of the RTI Act, 2005 specifies 30 days (48 hours for life or liberty).', 'Right to Information');

INSERT IGNORE INTO quiz_options (id, question_id, option_text, is_correct) VALUES
(1, 1, 'Article 39A', TRUE),
(2, 1, 'Article 370', FALSE),
(3, 1, 'Article 356', FALSE),
(4, 1, 'Article 110', FALSE),
(5, 2, '15100', TRUE),
(6, 2, '1000', FALSE),
(7, 2, '1800-000', FALSE),
(8, 2, '12345', FALSE),
(9, 3, '30 days', TRUE),
(10, 3, '180 days', FALSE),
(11, 3, '7 days', FALSE),
(12, 3, '365 days', FALSE);
