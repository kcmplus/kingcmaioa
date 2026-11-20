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
package com.kingcmaioa.ureport.cell.down;

import com.kingcmaioa.ureport.cell.DuplicateType;
import com.kingcmaioa.ureport.model.Cell;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Setter
@Getter
public class DownDuplocatorWrapper {
    private String mainCellName;
    private List<CellDownDuplicator> mainCellChildren = new ArrayList<>();
    private List<CellDownDuplicator> cellDuplicators = new ArrayList<>();
    private Map<Cell, List<CellDownDuplicator>> createNewDuplicatorsMap = new HashMap<>();
    private List<Cell> duplicatorCells = new ArrayList<>();

    public DownDuplocatorWrapper(String mainCellName) {
        this.mainCellName = mainCellName;
    }

    public void addCellDownDuplicator(CellDownDuplicator duplicator) {
        if (duplicator.getDuplicateType().equals(DuplicateType.Duplicate)) {
            addCellDownDuplicatorToMap(duplicator);
        } else {
            cellDuplicators.add(duplicator);
            duplicatorCells.add(duplicator.getCell());
        }
    }

    private void addCellDownDuplicatorToMap(CellDownDuplicator duplicator) {
        Cell leftParentCell = duplicator.getCell().getLeftParentCell();
        if (leftParentCell.getName().equals(mainCellName)) {
            mainCellChildren.add(duplicator);
        }
        List<CellDownDuplicator> list = null;
        if (createNewDuplicatorsMap.containsKey(leftParentCell)) {
            list = createNewDuplicatorsMap.get(leftParentCell);
        } else {
            list = new ArrayList<>();
            createNewDuplicatorsMap.put(leftParentCell, list);
        }
        list.add(duplicator);
    }

    public boolean contains(Cell cell) {
        return duplicatorCells.contains(cell);
    }

    public List<CellDownDuplicator> getMainCellChildren() {
        return mainCellChildren;
    }

    public List<CellDownDuplicator> fetchChildrenDuplicator(Cell leftParentCell) {
        return createNewDuplicatorsMap.get(leftParentCell);
    }

}
