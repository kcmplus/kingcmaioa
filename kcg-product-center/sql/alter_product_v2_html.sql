-- 供应链商品库 v2: 按 kcg-pages.html 补字段(幂等)
DROP PROCEDURE IF EXISTS sp_kcg_add_col;
DELIMITER $$
CREATE PROCEDURE sp_kcg_add_col(IN t VARCHAR(64),IN c VARCHAR(64),IN d TEXT)
BEGIN IF NOT EXISTS(SELECT 1 FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME=t AND COLUMN_NAME=c) THEN SET @s=CONCAT('ALTER TABLE `',t,'` ADD COLUMN ',d);PREPARE st FROM @s;EXECUTE st;DEALLOCATE PREPARE st;END IF;END$$
DELIMITER ;
CALL sp_kcg_add_col('mt_kcg_product','kcgId','`kcgId` varchar(32) NULL COMMENT ''kcg001''');
CALL sp_kcg_add_col('mt_kcg_product','unifiedIngredientStatus','`unifiedIngredientStatus` varchar(32) DEFAULT ''pending'' COMMENT ''pending/auditing/passed/us_label''');
CALL sp_kcg_add_col('mt_kcg_product','unifiedIngredientFile','`unifiedIngredientFile` longtext COMMENT ''JSON''');
CALL sp_kcg_add_col('mt_kcg_product','unifiedIngredientVer','`unifiedIngredientVer` varchar(32) NULL');
CALL sp_kcg_add_col('mt_kcg_product','supplierDocStatus','`supplierDocStatus` varchar(32) DEFAULT ''pending''');
CALL sp_kcg_add_col('mt_kcg_product','supplierCount','`supplierCount` int DEFAULT 0');
CALL sp_kcg_add_col('mt_kcg_product','priceRangeCny','`priceRangeCny` varchar(64) NULL');
CALL sp_kcg_add_col('mt_kcg_product','priceRangeUsd','`priceRangeUsd` varchar(64) NULL');
CALL sp_kcg_add_col('mt_kcg_product','shelfLifePromise','`shelfLifePromise` varchar(64) NULL');
CALL sp_kcg_add_col('mt_kcg_product','remainShelfPromise','`remainShelfPromise` varchar(64) NULL');
CALL sp_kcg_add_col('mt_kcg_product','domesticStock','`domesticStock` decimal(14,3) DEFAULT 0');
CALL sp_kcg_add_col('mt_kcg_product','transitStock','`transitStock` decimal(14,3) DEFAULT 0');
CALL sp_kcg_add_col('mt_kcg_product','usStock','`usStock` decimal(14,3) DEFAULT 0');
CALL sp_kcg_add_col('mt_kcg_product','clueOrderCount','`clueOrderCount` int DEFAULT 0');
CALL sp_kcg_add_col('mt_kcg_product','clueOrderQty','`clueOrderQty` decimal(14,3) DEFAULT 0');
CALL sp_kcg_add_col('mt_kcg_product','storeOrderCount','`storeOrderCount` int DEFAULT 0');
CALL sp_kcg_add_col('mt_kcg_product','storeOrderQty','`storeOrderQty` decimal(14,3) DEFAULT 0');
CALL sp_kcg_add_col('mt_kcg_product','stockLocation','`stockLocation` varchar(32) NULL');
CALL sp_kcg_add_col('mt_kcg_product','clueSyncStatus','`clueSyncStatus` int DEFAULT 0 COMMENT ''0未同步1已同步预留''');
CALL sp_kcg_add_col('mt_kcg_product','clueSyncTime','`clueSyncTime` datetime NULL');
CALL sp_kcg_add_col('mt_kcg_product_supplier','supplierRegion','`supplierRegion` varchar(20) NULL');
CALL sp_kcg_add_col('mt_kcg_product_supplier','countryCity','`countryCity` varchar(100) NULL');
CALL sp_kcg_add_col('mt_kcg_product_supplier','legalPerson','`legalPerson` varchar(100) NULL');
CALL sp_kcg_add_col('mt_kcg_product_supplier','regAddress','`regAddress` text');
CALL sp_kcg_add_col('mt_kcg_product_supplier','businessAddress','`businessAddress` text');
CALL sp_kcg_add_col('mt_kcg_product_supplier','buyerOwner','`buyerOwner` varchar(64) NULL');
CALL sp_kcg_add_col('mt_kcg_product_supplier','partnerLevel','`partnerLevel` varchar(32) NULL');
CALL sp_kcg_add_col('mt_kcg_product_supplier','mainCategory','`mainCategory` varchar(64) NULL');
CALL sp_kcg_add_col('mt_kcg_product_supplier','bankName','`bankName` varchar(128) NULL');
CALL sp_kcg_add_col('mt_kcg_product_supplier','bankAccountNo','`bankAccountNo` varchar(64) NULL');
CALL sp_kcg_add_col('mt_kcg_product_supplier','currency','`currency` varchar(16) DEFAULT ''CNY''');
CALL sp_kcg_add_col('mt_kcg_product_supplier','isJoint','`isJoint` int DEFAULT 0');
CALL sp_kcg_add_col('mt_kcg_product_supplier','outerBoxSize','`outerBoxSize` varchar(64) NULL');
CALL sp_kcg_add_col('mt_kcg_product_supplier','outerBoxWeight','`outerBoxWeight` decimal(10,3) NULL');
CALL sp_kcg_add_col('mt_kcg_product_supplier','shelfLifeMonths','`shelfLifeMonths` int NULL');
CALL sp_kcg_add_col('mt_kcg_product_supplier','remainMonths','`remainMonths` int NULL');
CALL sp_kcg_add_col('mt_kcg_product_supplier','verifyPath','`verifyPath` varchar(32) NULL');
CALL sp_kcg_add_col('mt_kcg_product_supplier','verifyStatus','`verifyStatus` varchar(32) DEFAULT ''pending''');
CALL sp_kcg_add_col('mt_kcg_product_supplier','ingredientFile','`ingredientFile` longtext');
CALL sp_kcg_add_col('mt_kcg_product_supplier','certFile','`certFile` longtext');
CALL sp_kcg_add_col('mt_kcg_product_supplier','latestArrivalDate','`latestArrivalDate` date NULL');
DROP PROCEDURE IF EXISTS sp_kcg_add_col;
