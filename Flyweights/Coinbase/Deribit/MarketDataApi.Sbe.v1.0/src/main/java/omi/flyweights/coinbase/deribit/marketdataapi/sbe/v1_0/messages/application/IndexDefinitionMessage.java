package omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.messages.application;

import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.types.Codec;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.types.Flyweight;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.types.Message;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.types.TextView;

/**
 * Represents the IndexDefinitionMessage message from the MarketDataApi protocol.
 *
 * <p>
 * IndexDefinitionMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IndexDefinitionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Index Definition Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 136;

    /**
     * Where {@link #indexId()} starts, from the message's start.
     */
    public static final int INDEX_ID_OFFSET = 0;

    /**
     * Where {@link #nameField()} starts, from the message's start.
     */
    public static final int NAME_OFFSET = 8;

    private final TextView nameFieldView = new TextView(128, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IndexDefinitionMessage() {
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
     * indexId
     *
     * @return the value
     */
    public long indexId() {
        return Codec.getLongLE(buffer, offset + INDEX_ID_OFFSET);
    }

    /**
     * name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView nameField() {
        return nameFieldView.wrap(buffer, offset + NAME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("indexId=").append(indexId());
        builder.append(", nameField=").append(nameField());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
