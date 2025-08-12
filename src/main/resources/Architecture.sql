-----------------------------------------------------------------------
-----------------  Declaring the System Values table  -----------------
-----------------------------------------------------------------------
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO

CREATE TABLE [dbo].[system_values](
	[id] [bigint] NOT NULL,
	[type] [varchar](255) NOT NULL,
	[value] [varchar](255) NOT NULL,
	[show_value] [varchar](255) NOT NULL,
	[alive] [bit] NOT NULL,
    [created_by] [varchar](50) NOT NULL,
    [created_date] [datetime2](6) NULL,
    [last_modified_by] [varchar](50) NOT NULL,
    [last_modified_date] [datetime2](6) NULL,

    PRIMARY KEY CLUSTERED([id] ASC) WITH (STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY])
    ON [PRIMARY]
GO

ALTER TABLE [dbo].[system_values] ADD  DEFAULT ((1)) FOR [alive]
GO

ALTER TABLE [dbo].[system_values]  WITH CHECK ADD CHECK  (([type]='ACCESS_LEVEL' OR [type]='MODULE'))
GO

-----------------------------------------------------------------------
---------------------  Declaring the Roles table  ---------------------
-----------------------------------------------------------------------

SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO

CREATE TABLE [dbo].[roles](
	[id] [bigint] NOT NULL,
	[name] [varchar](50) NOT NULL,
	[description] [text] NULL,
	[alive] [bit] NOT NULL,
    [created_by] [varchar](50) NOT NULL,
    [created_date] [datetime2](6) NULL,
    [last_modified_by] [varchar](50) NOT NULL,
    [last_modified_date] [datetime2](6) NULL,

    PRIMARY KEY CLUSTERED ([id] ASC) WITH (STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF)
    ON [PRIMARY], CONSTRAINT [UKofx66keruapi6vyqpv6f2or37] UNIQUE NONCLUSTERED ([name] ASC)
    WITH (STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY])
    ON [PRIMARY] TEXTIMAGE_ON [PRIMARY]
GO

ALTER TABLE [dbo].[roles] ADD  DEFAULT ((1)) FOR [alive]
GO

-----------------------------------------------------------------------
------------------  Declaring the Role Access table  ------------------
-----------------------------------------------------------------------

SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO

CREATE TABLE [dbo].[role_access](
	[id] [bigint] NOT NULL,
	[module] [varchar](50) NOT NULL,
	[permissions] [varchar](255) NOT NULL,
	[role_id] [bigint] NULL,
	[alive] [bit] NOT NULL,
    [created_by] [varchar](50) NOT NULL,
    [created_date] [datetime2](6) NULL,
    [last_modified_by] [varchar](50) NOT NULL,
    [last_modified_date] [datetime2](6) NULL,

    PRIMARY KEY CLUSTERED ([id] ASC) WITH (STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF)
    ON [PRIMARY]) ON [PRIMARY]
GO

ALTER TABLE [dbo].[role_access] ADD  DEFAULT ((1)) FOR [alive]
GO

ALTER TABLE [dbo].[role_access]  WITH CHECK ADD  CONSTRAINT [FKn9xcmxjxq6cv8hj88gyvmbmll] FOREIGN KEY([role_id])
    REFERENCES [dbo].[roles] ([id])
GO

ALTER TABLE [dbo].[role_access] CHECK CONSTRAINT [FKn9xcmxjxq6cv8hj88gyvmbmll]
GO

-----------------------------------------------------------------------
-------------------  Declaring the Addresses table  -------------------
-----------------------------------------------------------------------

SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO

CREATE TABLE [dbo].[address](
	[id] [bigint] NOT NULL,
	[street] [varchar](255) NOT NULL,
	[exterior_number] [varchar](20) NOT NULL,
	[interior_number] [varchar](20) NULL,
	[colony] [varchar](255) NOT NULL,
	[municipality_or_delegation] [varchar](50) NOT NULL,
	[city] [varchar](50) NOT NULL,
	[state] [varchar](50) NOT NULL,
	[country] [varchar](10) NOT NULL,
	[zip_code] [varchar](5) NOT NULL,
	[reference] [varchar](255) NULL,
	[alive] [bit] NOT NULL,
    [created_by] [varchar](50) NOT NULL,
    [created_date] [datetime2](6) NULL,
    [last_modified_by] [varchar](50) NOT NULL,
    [last_modified_date] [datetime2](6) NULL,

    PRIMARY KEY CLUSTERED([id] ASC) WITH (STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY])
    ON [PRIMARY]
GO

ALTER TABLE [dbo].[address] ADD  DEFAULT ((1)) FOR [alive]
GO

-----------------------------------------------------------------------
-------------------  Declaring the Branches table  -------------------
-----------------------------------------------------------------------

SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO

CREATE TABLE [dbo].[branches](
	[id] [bigint] NOT NULL,
	[cost_center] [varchar](50) NOT NULL,
	[manager] [varchar](50) NOT NULL,
	[attention] [varchar](255) NOT NULL,
	[recipient] [varchar](255) NULL,
	[phone_number] [varchar](25) NULL,
	[email] [varchar](255) NULL,
	[address_id] [bigint] NOT NULL,
	[alive] [bit] NOT NULL,
    [created_by] [varchar](50) NOT NULL,
    [created_date] [datetime2](6) NULL,
    [last_modified_by] [varchar](50) NOT NULL,
    [last_modified_date] [datetime2](6) NULL,

    PRIMARY KEY CLUSTERED ([id] ASC) WITH (STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF)
    ON [PRIMARY], CONSTRAINT [UKrxvfrqgr1idskhjp2o9450o41] UNIQUE NONCLUSTERED ([cost_center] ASC)
    WITH (STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY],
    CONSTRAINT [UKsso4qs3ra16dgy84ooadl8aan] UNIQUE NONCLUSTERED
    ([address_id] ASC) WITH (STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY])
    ON [PRIMARY]
GO

ALTER TABLE [dbo].[branches] ADD  DEFAULT ((1)) FOR [alive]
GO

ALTER TABLE [dbo].[branches]  WITH CHECK ADD  CONSTRAINT [FKftwc084osodj17nmlduxqr563] FOREIGN KEY([address_id])
    REFERENCES [dbo].[address] ([id])
GO

ALTER TABLE [dbo].[branches] CHECK CONSTRAINT [FKftwc084osodj17nmlduxqr563]
GO

-----------------------------------------------------------------------
-----------------  Declaring the Collaborators table  -----------------
-----------------------------------------------------------------------

SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO

CREATE TABLE [dbo].[collaborators](
	[id] [bigint] NOT NULL,
	[name] [varchar](150) NOT NULL,
	[first_surname] [varchar](150) NOT NULL,
	[second_surname] [varchar](150) NULL,
	[birthdate] [date] NULL,
	[phone_number] [varchar](25) NULL,
	[email] [varchar](255) NULL,
	[address_id] [bigint] NULL,
	[alive] [bit] NOT NULL,
    [created_by] [varchar](50) NOT NULL,
    [created_date] [datetime2](6) NULL,
    [last_modified_by] [varchar](50) NOT NULL,
    [last_modified_date] [datetime2](6) NULL,

    PRIMARY KEY CLUSTERED ([id] ASC) WITH (STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF)
    ON [PRIMARY]) ON [PRIMARY]
GO

ALTER TABLE [dbo].[collaborators] ADD  DEFAULT ((1)) FOR [alive]
GO

ALTER TABLE [dbo].[collaborators]  WITH CHECK ADD  CONSTRAINT [FKekk4ey6h9lomftvxivfp3pugi] FOREIGN KEY([address_id])
    REFERENCES [dbo].[address] ([id])
GO

ALTER TABLE [dbo].[collaborators] CHECK CONSTRAINT [FKekk4ey6h9lomftvxivfp3pugi]
GO

-----------------------------------------------------------------------
---------------------  Declaring the Users table  ---------------------
-----------------------------------------------------------------------

SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO

CREATE TABLE [dbo].[users](
	[id] [bigint] NOT NULL,
	[email] [varchar](255) NOT NULL,
	[username] [varchar](50) NOT NULL,
	[password] [varchar](255) NOT NULL,
	[collaborator_id] [bigint] NULL,
	[super_user] [bit] NOT NULL,
	[alive] [bit] NOT NULL,
    [created_by] [varchar](50) NOT NULL,
    [created_date] [datetime2](6) NULL,
    [last_modified_by] [varchar](50) NOT NULL,
    [last_modified_date] [datetime2](6) NULL,

    PRIMARY KEY CLUSTERED ([id] ASC) WITH (STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF)
    ON [PRIMARY], CONSTRAINT [UK6dotkott2kjsp8vw4d0m25fb7] UNIQUE NONCLUSTERED ([email] ASC)
    WITH (STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF)
    ON [PRIMARY], CONSTRAINT [UKr43af9ap4edm43mmtq01oddj6] UNIQUE NONCLUSTERED ([username] ASC)
    WITH (STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]) ON [PRIMARY]
GO

ALTER TABLE [dbo].[users] ADD  DEFAULT ((1)) FOR [alive]
GO

ALTER TABLE [dbo].[users] ADD  DEFAULT ((0)) FOR [super_user]
GO

ALTER TABLE [dbo].[users]  WITH CHECK ADD  CONSTRAINT [FK5l9vvrvligeresq2wiimerk70] FOREIGN KEY([collaborator_id])
    REFERENCES [dbo].[collaborators] ([id])
GO

ALTER TABLE [dbo].[users] CHECK CONSTRAINT [FK5l9vvrvligeresq2wiimerk70]
GO

-----------------------------------------------------------------------
------------------  Declaring the Users Roles table  ------------------
-----------------------------------------------------------------------

SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO

CREATE TABLE [dbo].[user_roles](
	[user_id] [bigint] NOT NULL,
	[role_id] [bigint] NOT NULL)
	ON [PRIMARY]
GO

ALTER TABLE [dbo].[user_roles]  WITH CHECK ADD  CONSTRAINT [FKh8ciramu9cc9q3qcqiv4ue8a6] FOREIGN KEY([role_id])
    REFERENCES [dbo].[roles] ([id])
GO

ALTER TABLE [dbo].[user_roles] CHECK CONSTRAINT [FKh8ciramu9cc9q3qcqiv4ue8a6]
GO

ALTER TABLE [dbo].[user_roles]  WITH CHECK ADD  CONSTRAINT [FKhfh9dx7w3ubf1co1vdev94g3f] FOREIGN KEY([user_id])
    REFERENCES [dbo].[users] ([id])
GO

ALTER TABLE [dbo].[user_roles] CHECK CONSTRAINT [FKhfh9dx7w3ubf1co1vdev94g3f]
GO

-----------------------------------------------------------------------
-----------------  Declaring the Users Branches table  ----------------
-----------------------------------------------------------------------

SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO

CREATE TABLE [dbo].[user_branches](
	[user_id] [bigint] NOT NULL,
	[branch_id] [bigint] NOT NULL)
	ON [PRIMARY]
GO

ALTER TABLE [dbo].[user_branches]  WITH CHECK ADD  CONSTRAINT [FKg2946lycn8eakmt5i6l0xaq53] FOREIGN KEY([branch_id])
    REFERENCES [dbo].[branches] ([id])
GO

ALTER TABLE [dbo].[user_branches] CHECK CONSTRAINT [FKg2946lycn8eakmt5i6l0xaq53]
GO

ALTER TABLE [dbo].[user_branches]  WITH CHECK ADD  CONSTRAINT [FKtdeftymo1mk999qigob1ji2p0] FOREIGN KEY([user_id])
    REFERENCES [dbo].[users] ([id])
GO

ALTER TABLE [dbo].[user_branches] CHECK CONSTRAINT [FKtdeftymo1mk999qigob1ji2p0]
GO

-----------------------------------------------------------------------
-----------------  Declaring the States table  ----------------
-----------------------------------------------------------------------

SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO

CREATE TABLE [dbo].[states](
	[id] [bigint] NOT NULL,
	[name] [varchar](50) NOT NULL,
	[alive] [bit] NOT NULL,
	[created_by] [varchar](50) NOT NULL,
	[created_date] [datetime2](6) NULL,
	[last_modified_by] [varchar](50) NOT NULL,
	[last_modified_date] [datetime2](6) NULL,
	PRIMARY KEY CLUSTERED ([id] ASC) WITH (STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF)
	ON [PRIMARY], CONSTRAINT [UKnau09mwrvhjj0n0a6gfo5xmp3] UNIQUE NONCLUSTERED ([name] ASC)
	WITH (STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO

ALTER TABLE [dbo].[states] ADD  DEFAULT ((1)) FOR [alive]
GO

-----------------------------------------------------------------------
-----------------  Declaring the Municipalities table  ----------------
-----------------------------------------------------------------------

SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO

CREATE TABLE [dbo].[municipalities](
	[id] [bigint] NOT NULL,
	[state_id] [bigint] NULL,
	[name] [varchar](100) NOT NULL,
	[alive] [bit] NOT NULL,
	[created_by] [varchar](50) NOT NULL,
	[created_date] [datetime2](6) NULL,
	[last_modified_by] [varchar](50) NOT NULL,
	[last_modified_date] [datetime2](6) NULL,
	PRIMARY KEY CLUSTERED ([id] ASC) WITH (STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF)
	ON [PRIMARY]
) ON [PRIMARY]
GO

ALTER TABLE [dbo].[municipalities] ADD  DEFAULT ((1)) FOR [alive]
GO

ALTER TABLE [dbo].[municipalities]  WITH CHECK ADD  CONSTRAINT [FK539bqc43gn4d8uk9dwrph81q0] FOREIGN KEY([state_id])
REFERENCES [dbo].[states] ([id])
GO

ALTER TABLE [dbo].[municipalities] CHECK CONSTRAINT [FK539bqc43gn4d8uk9dwrph81q0]
GO

-----------------------------------------------------------------------
-----------------  Declaring the Postal Codes table  ----------------
-----------------------------------------------------------------------

SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO

CREATE TABLE [dbo].[postal_codes](
	[id] [bigint] NOT NULL,
	[municipality_id] [bigint] NULL,
	[postal_code] [varchar](5) NOT NULL,
	PRIMARY KEY CLUSTERED ([id] ASC) WITH (STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF)
	ON [PRIMARY],
 CONSTRAINT [UKg2hm78ki5kcxnvsctbkyqcfs6] UNIQUE NONCLUSTERED ([postal_code] ASC)
 WITH (STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO

ALTER TABLE [dbo].[postal_codes]  WITH CHECK ADD  CONSTRAINT [FKkvrv0jl1nr1i0c6wtcoimqhpd] FOREIGN KEY([municipality_id])
REFERENCES [dbo].[municipalities] ([id])
GO

ALTER TABLE [dbo].[postal_codes] CHECK CONSTRAINT [FKkvrv0jl1nr1i0c6wtcoimqhpd]
GO

-----------------------------------------------------------------------
-----------------  Declaring the Zone Settings table  ----------------
-----------------------------------------------------------------------

SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO

CREATE TABLE [dbo].[zone_settings](
	[id] [bigint] NOT NULL,
	[postal_code_id] [bigint] NULL,
	[courier] [varchar](25) NOT NULL,
	[zone] [bigint] NOT NULL,
	PRIMARY KEY CLUSTERED ([id] ASC) WITH (STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF)
	ON [PRIMARY]
) ON [PRIMARY]
GO

ALTER TABLE [dbo].[zone_settings]  WITH CHECK ADD  CONSTRAINT [FK9exhon3xny1meq31ae251tb63] FOREIGN KEY([postal_code_id])
REFERENCES [dbo].[postal_codes] ([id])
GO

ALTER TABLE [dbo].[zone_settings] CHECK CONSTRAINT [FK9exhon3xny1meq31ae251tb63]
GO

-----------------------------------------------------------------------
----------------  DOP ALL TABLES  -----------------
-----------------------------------------------------------------------

--USE [Courier_Dev]
--GO
    --IF  EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[zone_settings]') AND type in (N'U'))
		--DROP TABLE [dbo].[zone_settings];

    --IF  EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[postal_codes]') AND type in (N'U'))
		--DROP TABLE [dbo].[postal_codes];

    --IF  EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[municipalities]') AND type in (N'U'))
		--DROP TABLE [dbo].[municipalities];

    --IF  EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[states]') AND type in (N'U'))
		--DROP TABLE [dbo].[states];

	--IF  EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[user_roles]') AND type in (N'U'))
		--DROP TABLE [dbo].[user_roles];

	--IF  EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[user_branches]') AND type in (N'U'))
		--DROP TABLE [dbo].[user_branches];

	--IF  EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[users]') AND type in (N'U'))
		--DROP TABLE [dbo].[users];

	--IF  EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[collaborators]') AND type in (N'U'))
		--DROP TABLE [dbo].[collaborators];

	--IF  EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[branches]') AND type in (N'U'))
		--DROP TABLE [dbo].[branches];

	--IF  EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[address]') AND type in (N'U'))
		--DROP TABLE [dbo].[address];

	--IF  EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[role_access]') AND type in (N'U'))
		--DROP TABLE [dbo].[role_access];

	--IF  EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[roles]') AND type in (N'U'))
		--DROP TABLE [dbo].[roles];

	--IF  EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[system_values]') AND type in (N'U'))
		--DROP TABLE [dbo].[system_values];
--GO