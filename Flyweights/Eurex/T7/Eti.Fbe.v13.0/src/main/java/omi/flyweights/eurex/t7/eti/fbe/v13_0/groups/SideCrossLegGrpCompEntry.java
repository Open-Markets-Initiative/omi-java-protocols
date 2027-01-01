package omi.flyweights.eurex.t7.eti.fbe.v13_0.groups;

import omi.flyweights.eurex.t7.eti.fbe.v13_0.enums.LegInputSource;
import omi.flyweights.eurex.t7.eti.fbe.v13_0.enums.LegPositionEffect;
import omi.flyweights.eurex.t7.eti.fbe.v13_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v13_0.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v13_0.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Side Cross Leg Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class SideCrossLegGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #legInputSource()} starts, from the entry's start.
     */
    public static final int LEG_INPUT_SOURCE_OFFSET = 0;

    /**
     * Where {@link #legPositionEffect()} starts, from the entry's start.
     */
    public static final int LEG_POSITION_EFFECT_OFFSET = 1;

    /**
     * Where {@link #legAccount()} starts, from the entry's start.
     */
    public static final int LEG_ACCOUNT_OFFSET = 2;

    private final TextView legAccountView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public SideCrossLegGrpCompEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * Leg Input Source
     *
     * @return the value, or null when the protocol declares none for {@link #legInputSourceRaw()}
     */
    public LegInputSource legInputSource() {
        return LegInputSource.get(legInputSourceRaw());
    }

    /**
     * Leg Input Source
     *
     * @return the value as it was sent
     */
    public short legInputSourceRaw() {
        return (short) (buffer.getByte(offset + LEG_INPUT_SOURCE_OFFSET) & 0xFF);
    }

    /**
     * Leg Position Effect
     *
     * @return the value, or null when the protocol declares none for {@link #legPositionEffectRaw()}
     */
    public LegPositionEffect legPositionEffect() {
        return LegPositionEffect.get(legPositionEffectRaw());
    }

    /**
     * Leg Position Effect
     *
     * @return the value as it was sent
     */
    public char legPositionEffectRaw() {
        return (char) (buffer.getByte(offset + LEG_POSITION_EFFECT_OFFSET) & 0xFF);
    }

    /**
     * Leg Account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView legAccount() {
        return legAccountView.wrap(buffer, offset + LEG_ACCOUNT_OFFSET);
    }

    /**
     * Leg Account
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long legAccountRaw() {
        return (Codec.getShortBE(buffer, offset + LEG_ACCOUNT_OFFSET) & 0xFFFFL);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        LegInputSource legInputSource = legInputSource();
        if (legInputSource == null) {
            builder.append("legInputSource=").append(legInputSourceRaw());
        }
        else {
            builder.append("legInputSource=").append(legInputSource.name());
        }
        LegPositionEffect legPositionEffect = legPositionEffect();
        if (legPositionEffect == null) {
            builder.append(", legPositionEffect=").append(legPositionEffectRaw());
        }
        else {
            builder.append(", legPositionEffect=").append(legPositionEffect.name());
        }
        builder.append(", legAccount=").append(legAccount());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
