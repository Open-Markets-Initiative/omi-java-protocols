package omi.flyweights.eurex.t7.eti.fbe.v13_0.groups;

import omi.flyweights.eurex.t7.eti.fbe.v13_0.enums.LegPositionEffect;
import omi.flyweights.eurex.t7.eti.fbe.v13_0.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v13_0.types.TextView;

/**
 * One entry of Leg Ord Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class LegOrdGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #legAccount()} starts, from the entry's start.
     */
    public static final int LEG_ACCOUNT_OFFSET = 0;

    /**
     * Where {@link #legPositionEffect()} starts, from the entry's start.
     */
    public static final int LEG_POSITION_EFFECT_OFFSET = 2;

    private final TextView legAccountView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public LegOrdGrpCompEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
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
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("legAccount=").append(legAccount());
        LegPositionEffect legPositionEffect = legPositionEffect();
        if (legPositionEffect == null) {
            builder.append(", legPositionEffect=").append(legPositionEffectRaw());
        }
        else {
            builder.append(", legPositionEffect=").append(legPositionEffect.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
