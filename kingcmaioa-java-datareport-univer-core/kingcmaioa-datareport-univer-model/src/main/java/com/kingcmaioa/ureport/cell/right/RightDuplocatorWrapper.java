/**
 *  Kingcmaioa License Agreement
 * Copyright (c) 2018-2099, http://www.kcm123.com. All rights reserved.
 * <p>
 * Use of this software is governed by the Kingcmaioa License Agreement
 * obtained after purchasing a license from Kingcmaioa.
 * <p>
 * 1. This software is for development use only under a valid license
 * from Kingcmaioa.
 * <p>
 * 2. Redistribution of this software's source code to any third party
 * without a commercial license is strictly prohibited.
 * <p>
 * 3. Licensees may copyright their own code but cannot use segments
 * from this software for such purposes. Copyright of this software
 * remains with Kingcmaioa.
 * <p>
 * Using this software signifies agreement to this License, and the software
 * must not be used for illegal purposes.
 * <p>
 * THIS KingcmaioaSofttware IS PROVIDED "AS IS", WITHOUT WARRANTY. The author is
 * not liable for any claims arising from Kingcmaioa or illegal development.
 * <p>
 * Author: 高玥贸易有限公司
 */
package com.kingcmaioa.ureport.cell.right;

import com.kingcmaioa.ureport.cell.DuplicateType;
import com.kingcmaioa.ureport.model.Cell;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author
 * @since 2月25日
 */
@Setter
@Getter
public class RightDuplocatorWrapper {
    private String mainCellName;
    private List<CellRightDuplicator> mainCellChildren = new ArrayList<>();
    private List<CellRightDuplicator> cellDuplicators = new ArrayList<>();
    private Map<Cell, List<CellRightDuplicator>> createNewDuplicatorsMap = new HashMap<>();
    private List<Cell> duplicatorCells = new ArrayList<>();

    public RightDuplocatorWrapper(String mainCellName) {
        this.mainCellName = mainCellName;
    }

    public void addCellRightDuplicator(CellRightDuplicator duplicator) {
        if (duplicator.getDuplicateType().equals(DuplicateType.Duplicate)) {
            addCellRightDuplicatorToMap(duplicator);
        } else {
            cellDuplicators.add(duplicator);
            duplicatorCells.add(duplicator.getCell());
        }
    }

    private void addCellRightDuplicatorToMap(CellRightDuplicator duplicator) {
        Cell topParentCell = duplicator.getCell().getTopParentCell();
        if (topParentCell.getName().equals(mainCellName)) {
            mainCellChildren.add(duplicator);
        }
        List<CellRightDuplicator> list = null;
        if (createNewDuplicatorsMap.containsKey(topParentCell)) {
            list = createNewDuplicatorsMap.get(topParentCell);
        } else {
            list = new ArrayList<>();
            createNewDuplicatorsMap.put(topParentCell, list);
        }
        list.add(duplicator);
    }

    public boolean contains(Cell cell) {
        return duplicatorCells.contains(cell);
    }

    public List<CellRightDuplicator> getMainCellChildren() {
        return mainCellChildren;
    }

    public List<CellRightDuplicator> fetchChildrenDuplicator(Cell topParentCell) {
        return createNewDuplicatorsMap.get(topParentCell);
    }

    public List<CellRightDuplicator> getCellDuplicators() {
        return cellDuplicators;
    }
}
