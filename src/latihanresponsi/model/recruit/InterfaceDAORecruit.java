/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package latihanresponsi.model.recruit;

import latihanresponsi.model.recruit.ModelRecruit;
import java.util.List;

/**
 *
 * @author Orions29
 */
public interface InterfaceDAORecruit {
    public void insert(ModelRecruit m);

    public void update(ModelRecruit m);

    public void delete(int id);

    public List<ModelRecruit> getAll();
}
