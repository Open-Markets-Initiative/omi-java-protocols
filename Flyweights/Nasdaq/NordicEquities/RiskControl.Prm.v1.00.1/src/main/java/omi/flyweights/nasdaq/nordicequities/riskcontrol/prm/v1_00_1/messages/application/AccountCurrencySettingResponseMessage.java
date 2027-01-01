package omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.messages.application;

import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.enums.BlowThroughProtection;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.enums.RejectAllFlag;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.types.Codec;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.types.Flyweight;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.types.Message;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.types.TextView;

/**
 * Represents the AccountCurrencySettingResponseMessage message from the RiskControl protocol.
 *
 * <p>
 * Indicates that the settings for a given PRM Account's currency have been updated
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AccountCurrencySettingResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Account Currency Setting Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 15;

    /**
     * Where {@link #userRefNum()} starts, from the message's start.
     */
    public static final int USER_REF_NUM_OFFSET = 0;

    /**
     * Where {@link #prmAccount()} starts, from the message's start.
     */
    public static final int PRM_ACCOUNT_OFFSET = 4;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 10;

    /**
     * Where {@link #rejectAllFlag()} starts, from the message's start.
     */
    public static final int REJECT_ALL_FLAG_OFFSET = 13;

    /**
     * Where {@link #blowThroughProtection()} starts, from the message's start.
     */
    public static final int BLOW_THROUGH_PROTECTION_OFFSET = 14;

    private final TextView prmAccountView = new TextView(6, (byte) ' ', false, true);

    private final TextView currencyView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AccountCurrencySettingResponseMessage() {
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
     * A unique sequential number starting from 1 at start of day
     *
     * @return the value
     */
    public long userRefNum() {
        return Codec.getIntBE(buffer, offset + USER_REF_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * PRM Account in which the settings apply
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView prmAccount() {
        return prmAccountView.wrap(buffer, offset + PRM_ACCOUNT_OFFSET);
    }

    /**
     * PRM Account in which the settings apply
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long prmAccountRaw() {
        return Codec.getUnsigned6BE(buffer, offset + PRM_ACCOUNT_OFFSET);
    }

    /**
     * Currency in which the settings apply
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Currency in which the settings apply
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Reject all orders, previous value kept if ?
     *
     * @return the value, or null when the protocol declares none for {@link #rejectAllFlagRaw()}
     */
    public RejectAllFlag rejectAllFlag() {
        return RejectAllFlag.get(rejectAllFlagRaw());
    }

    /**
     * Reject all orders, previous value kept if ?
     *
     * @return the value as it was sent
     */
    public char rejectAllFlagRaw() {
        return (char) (buffer.getByte(offset + REJECT_ALL_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Enable blow through protection, previous value kept if ?
     *
     * @return the value, or null when the protocol declares none for {@link #blowThroughProtectionRaw()}
     */
    public BlowThroughProtection blowThroughProtection() {
        return BlowThroughProtection.get(blowThroughProtectionRaw());
    }

    /**
     * Enable blow through protection, previous value kept if ?
     *
     * @return the value as it was sent
     */
    public char blowThroughProtectionRaw() {
        return (char) (buffer.getByte(offset + BLOW_THROUGH_PROTECTION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("userRefNum=").append(userRefNum());
        builder.append(", prmAccount=").append(prmAccount());
        builder.append(", currency=").append(currency());
        RejectAllFlag rejectAllFlag = rejectAllFlag();
        if (rejectAllFlag == null) {
            builder.append(", rejectAllFlag=").append(rejectAllFlagRaw());
        }
        else {
            builder.append(", rejectAllFlag=").append(rejectAllFlag.name());
        }
        BlowThroughProtection blowThroughProtection = blowThroughProtection();
        if (blowThroughProtection == null) {
            builder.append(", blowThroughProtection=").append(blowThroughProtectionRaw());
        }
        else {
            builder.append(", blowThroughProtection=").append(blowThroughProtection.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
