package omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.messages.application;

import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.enums.AnonymousSetting;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.enums.GmfSetting;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.enums.MocEligible;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.types.Codec;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.types.Flyweight;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.types.Message;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.types.TextView;

/**
 * Represents the SymbolDynamicsMessage message from the Retransmission protocol.
 *
 * <p>
 * Values and rules for a symbol that can be updated intra-day. Sent for every symbol in the morning, and again during the day if a symbol changes.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SymbolDynamicsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Symbol Dynamics Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 35;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 4;

    /**
     * Where {@link #settlementTerm()} starts, from the message's start.
     */
    public static final int SETTLEMENT_TERM_OFFSET = 16;

    /**
     * Where {@link #gmfSetting()} starts, from the message's start.
     */
    public static final int GMF_SETTING_OFFSET = 24;

    /**
     * Where {@link #gmfVolume()} starts, from the message's start.
     */
    public static final int GMF_VOLUME_OFFSET = 25;

    /**
     * Where {@link #anonymousSetting()} starts, from the message's start.
     */
    public static final int ANONYMOUS_SETTING_OFFSET = 33;

    /**
     * Where {@link #mocEligible()} starts, from the message's start.
     */
    public static final int MOC_ELIGIBLE_OFFSET = 34;

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    private final TextView settlementTermView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SymbolDynamicsMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Nanoseconds since last Timestamp-Seconds message.
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntBE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Override Settlement Term. "T" = Cash Today (T+0), "N" = Non-Net, "R" = Non-Resident, or a Special Settlement Date in YYYYMMDD format. Left blank " " if default settlement.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView settlementTerm() {
        return settlementTermView.wrap(buffer, offset + SETTLEMENT_TERM_OFFSET);
    }

    /**
     * Override Settlement Term. "T" = Cash Today (T+0), "N" = Non-Net, "R" = Non-Resident, or a Special Settlement Date in YYYYMMDD format. Left blank " " if default settlement.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long settlementTermRaw() {
        return Codec.getLongBE(buffer, offset + SETTLEMENT_TERM_OFFSET);
    }

    /**
     * "Y" = GMF enabled, "N" = GMF disabled.
     *
     * @return the value, or null when the protocol declares none for {@link #gmfSettingRaw()}
     */
    public GmfSetting gmfSetting() {
        return GmfSetting.get(gmfSettingRaw());
    }

    /**
     * "Y" = GMF enabled, "N" = GMF disabled.
     *
     * @return the value as it was sent
     */
    public char gmfSettingRaw() {
        return (char) (buffer.getByte(offset + GMF_SETTING_OFFSET) & 0xFF);
    }

    /**
     * Volume of GMF order.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long gmfVolume() {
        return Codec.getLongBE(buffer, offset + GMF_VOLUME_OFFSET);
    }

    /**
     * "Y" = Anonymous enabled, "N" = Anonymous disabled.
     *
     * @return the value, or null when the protocol declares none for {@link #anonymousSettingRaw()}
     */
    public AnonymousSetting anonymousSetting() {
        return AnonymousSetting.get(anonymousSettingRaw());
    }

    /**
     * "Y" = Anonymous enabled, "N" = Anonymous disabled.
     *
     * @return the value as it was sent
     */
    public char anonymousSettingRaw() {
        return (char) (buffer.getByte(offset + ANONYMOUS_SETTING_OFFSET) & 0xFF);
    }

    /**
     * "Y" = MOC Eligible, "N" = Not MOC Eligible.
     *
     * @return the value, or null when the protocol declares none for {@link #mocEligibleRaw()}
     */
    public MocEligible mocEligible() {
        return MocEligible.get(mocEligibleRaw());
    }

    /**
     * "Y" = MOC Eligible, "N" = Not MOC Eligible.
     *
     * @return the value as it was sent
     */
    public char mocEligibleRaw() {
        return (char) (buffer.getByte(offset + MOC_ELIGIBLE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", symbol=").append(symbol());
        builder.append(", settlementTerm=").append(settlementTerm());
        GmfSetting gmfSetting = gmfSetting();
        if (gmfSetting == null) {
            builder.append(", gmfSetting=").append(gmfSettingRaw());
        }
        else {
            builder.append(", gmfSetting=").append(gmfSetting.name());
        }
        builder.append(", gmfVolume=").append(Long.toUnsignedString(gmfVolume()));
        AnonymousSetting anonymousSetting = anonymousSetting();
        if (anonymousSetting == null) {
            builder.append(", anonymousSetting=").append(anonymousSettingRaw());
        }
        else {
            builder.append(", anonymousSetting=").append(anonymousSetting.name());
        }
        MocEligible mocEligible = mocEligible();
        if (mocEligible == null) {
            builder.append(", mocEligible=").append(mocEligibleRaw());
        }
        else {
            builder.append(", mocEligible=").append(mocEligible.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
