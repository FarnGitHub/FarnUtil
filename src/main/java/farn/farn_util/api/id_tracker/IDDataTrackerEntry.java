package farn.farn_util.api.id_tracker;

import farn.farn_util.api.id_tracker.data_type.DataType;
import farn.farn_util.api.id_tracker.data_type.registry.DataTypeRegistry;
import net.minecraft.network.packet.Packet;
import net.modificationstation.stationapi.api.util.Identifier;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

public class IDDataTrackerEntry<T> {
    private final DataType<T> type;
    private final Identifier id;
    private T value;
    private boolean dirty;

    public IDDataTrackerEntry(DataType<T> type, Identifier id, T value) {
        super();
        this.id = id;
        this.value = value;
        this.type = type;
        this.dirty = true;
    }

    public static IDDataTrackerEntry<?> read(DataInputStream input) throws IOException {
        Identifier id = Identifier.of(Packet.readString(input, 32767));
        DataType<?> type = DataTypeRegistry.INSTANCE.get(input.readInt());
        if(type == null)
            throw new RuntimeException("Unknown data type for " + id);
        return type.readData(input, id);
    }

    public Identifier getId() {
        return this.id;
    }

    public void set(T value) {
        this.value = value;
    }

    public T get() {
        return this.value;
    }

    public DataType<T> getType() {
        return this.type;
    }

    public void write(DataOutputStream output) throws IOException {
        Packet.writeString(this.getId().toString(), output);
        output.writeInt(DataTypeRegistry.INSTANCE.getRawId(this.getType()));
        this.getType().writeData(output, this);
    }

    public boolean isDirty() {
        return this.dirty;
    }

    public void setDirty(boolean dirty) {
        this.dirty = dirty;
    }

    public void setSafely(Object value) {
        this.set(type.validate(value));
    }
}
