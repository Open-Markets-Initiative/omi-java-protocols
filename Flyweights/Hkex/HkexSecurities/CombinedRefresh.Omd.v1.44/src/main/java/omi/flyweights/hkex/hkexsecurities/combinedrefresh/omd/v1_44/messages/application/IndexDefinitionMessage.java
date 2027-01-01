package omi.flyweights.hkex.hkexsecurities.combinedrefresh.omd.v1_44.messages.application;

import omi.flyweights.hkex.hkexsecurities.combinedrefresh.omd.v1_44.enums.IndexSource;
import omi.flyweights.hkex.hkexsecurities.combinedrefresh.omd.v1_44.types.Codec;
import omi.flyweights.hkex.hkexsecurities.combinedrefresh.omd.v1_44.types.Flyweight;
import omi.flyweights.hkex.hkexsecurities.combinedrefresh.omd.v1_44.types.Message;
import omi.flyweights.hkex.hkexsecurities.combinedrefresh.omd.v1_44.types.TextView;

/**
 * Represents the IndexDefinitionMessage message from the CombinedRefresh protocol.
 *
 * <p>
 * The Index Definition message contains the static referential data for the given index and is generated at the start of the business day. May be re-disseminated during trading hours.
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
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #indexCode()} starts, from the message's start.
     */
    public static final int INDEX_CODE_OFFSET = 0;

    /**
     * Where {@link #indexSource()} starts, from the message's start.
     */
    public static final int INDEX_SOURCE_OFFSET = 11;

    /**
     * Where {@link #currencyCode()} starts, from the message's start.
     */
    public static final int CURRENCY_CODE_OFFSET = 12;

    private final TextView indexCodeView = new TextView(11, (byte) ' ', false, true);

    private final TextView currencyCodeView = new TextView(3, (byte) ' ', false, true);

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
     * Upstream source's index code or market information identifier.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexCode() {
        return indexCodeView.wrap(buffer, offset + INDEX_CODE_OFFSET);
    }

    /**
     * Index or market information source.
     *
     * @return the value, or null when the protocol declares none for {@link #indexSourceRaw()}
     */
    public IndexSource indexSource() {
        return IndexSource.get(indexSourceRaw());
    }

    /**
     * Index or market information source.
     *
     * @return the value as it was sent
     */
    public char indexSourceRaw() {
        return (char) (buffer.getByte(offset + INDEX_SOURCE_OFFSET) & 0xFF);
    }

    /**
     * Currency code of Index Turnover. Can be blank if not defined by third party index compilers.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currencyCode() {
        return currencyCodeView.wrap(buffer, offset + CURRENCY_CODE_OFFSET);
    }

    /**
     * Currency code of Index Turnover. Can be blank if not defined by third party index compilers.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currencyCodeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + CURRENCY_CODE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("indexCode=").append(indexCode());
        IndexSource indexSource = indexSource();
        if (indexSource == null) {
            builder.append(", indexSource=").append(indexSourceRaw());
        }
        else {
            builder.append(", indexSource=").append(indexSource.name());
        }
        builder.append(", currencyCode=").append(currencyCode());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
