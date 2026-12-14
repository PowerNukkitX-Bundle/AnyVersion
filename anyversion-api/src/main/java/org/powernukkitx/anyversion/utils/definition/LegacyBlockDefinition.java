package org.powernukkitx.anyversion.utils.definition;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.powernukkitx.anyversion.block.BlockState;

import java.util.Map;

@Getter
@RequiredArgsConstructor
public class LegacyBlockDefinition extends Definition {

    private final String name;
    private final int id;
    private final int runtimeId;
    private final Map<String, Object> states;

    @Override
    public boolean equals(Object obj) {
        if(obj instanceof BlockState state) {
            if(!name.equals(state.identifier())) return false;
            for(var entry : state.states().entrySet()) {
                Object value = entry.getValue();
                if(value instanceof Byte b) value = Integer.valueOf(b);
                if(states.containsKey(entry.getKey())) {
                    if(!value.equals(states.get(entry.getKey()))) return false;
                } else return false;
            }
            return true;
        }
        return super.equals(obj);
    }
}
