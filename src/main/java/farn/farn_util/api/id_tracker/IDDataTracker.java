package farn.farn_util.api.id_tracker;

import farn.farn_util.api.id_tracker.data_type.DataType;
import farn.farn_util.api.id_tracker.data_type.DataTypes;
import farn.farn_util.api.id_tracker.data_type.registry.DataTypeRegistry;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import net.modificationstation.stationapi.api.util.Identifier;

import javax.annotation.Nullable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.*;

@SuppressWarnings("unused")
public class IDDataTracker {
    private final Map<Identifier, IDDataTrackerEntry<?>> entries = new Reference2ObjectOpenHashMap<>();
    private boolean dirty;

    public <T> void startTracking(Identifier id, DataType<T> type, @Nullable T value) {
        if(this.entries.containsKey(id))
            throw new IllegalArgumentException("Duplicate id value for " + id + "!");
        if(value != null && !type.classType().isInstance(value))
            throw new ClassCastException(type.id() + " doesn't support " + value.getClass());
        if(!DataTypeRegistry.INSTANCE.containsId(type.id()))
            throw new IllegalArgumentException(type.id() + " must be registered in DataTypeRegistry!");
        this.entries.put(id, new IDDataTrackerEntry<>(type, id, type.validate(value)));
    }

    public <T> T get(Identifier id) {
        //noinspection unchecked
        return (T)getEntryOrThrow(id).get();
    }

    public void set(Identifier id, Object value) {
        IDDataTrackerEntry<?> entry = getEntryOrThrow(id);
        if (!Objects.equals(value, entry.get())) {
            entry.setSafely(value);
            entry.setDirty(true);
            this.dirty = true;
        }
    }

    public void startTracking(Identifier id, byte value) {
        startTracking(id, DataTypes.BYTE, value);
    }

    public void startTracking(Identifier id, short value) {
        startTracking(id, DataTypes.SHORT, value);
    }

    public void startTracking(Identifier id, int value) {
        startTracking(id, DataTypes.INTEGER, value);
    }

    public void startTracking(Identifier id, long value) {
        startTracking(id, DataTypes.LONG, value);
    }

    public void startTracking(Identifier id, float value) {
        startTracking(id, DataTypes.FLOAT, value);
    }

    public void startTracking(Identifier id, double value) {
        startTracking(id, DataTypes.DOUBLE, value);
    }

    public void startTracking(Identifier id, boolean value) {
        startTracking(id, DataTypes.BOOLEAN, value);
    }

    public void startTracking(Identifier id, String value) {
        startTracking(id, DataTypes.STRING, value);
    }

    public byte getByte(Identifier id) {
        return get(id);
    }

    public short getShort(Identifier id) {
        return get(id);
    }

    public int getInt(Identifier id) {
        return get(id);
    }

    public long getLong(Identifier id) {
        return get(id);
    }

    public float getFloat(Identifier id) {
        return get(id);
    }

    public double getDouble(Identifier id) {
        return get(id);
    }

    public boolean getBoolean(Identifier id) {
        return get(id);
    }

    public String getString(Identifier id) {
        return get(id);
    }

    public boolean isDirty() {
        return this.dirty;
    }

    public static void writeEntries(List<IDDataTrackerEntry<?>> entries, DataOutputStream output) throws IOException {
        if (entries != null) {
            output.writeInt(entries.size());
            for(IDDataTrackerEntry<?> entry : entries) entry.write(output);
        }
    }

    public ArrayList<IDDataTrackerEntry<?>> getDirtyEntries() {
        ArrayList<IDDataTrackerEntry<?>> list = new ArrayList<>();
        if (this.dirty) {
            for(IDDataTrackerEntry<?> entry : this.entries.values()) {
                if (entry.isDirty()) {
                    entry.setDirty(false);
                    list.add(entry);
                }
            }
        }

        this.dirty = false;
        return list;
    }

    public void writeAllEntries(DataOutputStream output) throws IOException {
        output.writeInt(this.entries.size());
        for(IDDataTrackerEntry<?> entry : this.entries.values())
            entry.write(output);
    }

    public static List<IDDataTrackerEntry<?>> readEntries(DataInputStream input) throws IOException{
        int size = input.readInt();

        if(size <= 0) return Collections.emptyList();
        List<IDDataTrackerEntry<?>> list = new ArrayList<>();

        do {
            list.add(IDDataTrackerEntry.read(input));
        } while (size-- > 0);

        return list;
    }


    public void writeUpdatedEntries(List<IDDataTrackerEntry<?>> entries) {
        for(IDDataTrackerEntry<?> newEntry : entries) {
            IDDataTrackerEntry<?> entry = getEntry(newEntry.getId());
            if (entry != null) entry.setSafely(newEntry.get());
        }

    }

    public Collection<IDDataTrackerEntry<?>> values() {
        return this.entries.values();
    }

    public IDDataTrackerEntry<?> getEntry(Identifier id) {
        return this.entries.get(id);
    }

    public IDDataTrackerEntry<?> getEntryOrThrow(Identifier id) {
        IDDataTrackerEntry<?> entry = this.entries.get(id);
        if(entry == null)
            throw new IllegalArgumentException("No data with id: " + id);
        return entry;
    }
}
