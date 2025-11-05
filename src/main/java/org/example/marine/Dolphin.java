package org.example.marine;

public class Dolphin extends MarineAnimal implements MarineIn {
    public Dolphin() {
        super("Дельфин");
    }

    @Override
    public void swim() {
        System.out.println(getName() + " плывет только вперёд, «заднего хода» он не имеет. Главным двигательным органом китообразных является хвост, передняя часть которого – это сжатый с боков стебель, а задняя – горизонтально расположенные хвостовые лопасти. Хвостовой стебель совершает движения вверх-вниз под действием мощных мышц туловища.");
    }
}